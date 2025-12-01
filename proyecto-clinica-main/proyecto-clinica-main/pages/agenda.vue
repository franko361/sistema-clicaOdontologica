<template>
    <div class="px-6 pb-4 mx-auto text-sm">
        <!-- Cabecera -->
        <div class="my-4">
            <div class="flex justify-between items-center mb-4">
                <div class="flex space-x-4">
                    <button
                        :class="['px-6 py-2 rounded-lg font-semibold', !vistaSemanal ? 'bg-[var(--secondary-color)] text-[var(--background-color)]' : 'bg-[var(--card-color2)]']"
                        @click="vistaSemanal = false">
                        Diaria
                    </button>
                    <button
                        :class="['px-4 py-2 rounded-lg font-semibold', vistaSemanal ? 'bg-[var(--secondary-color)] text-[var(--background-color)]' : 'bg-[var(--card-color2)]']"
                        @click="vistaSemanal = true">
                        Semanal
                    </button>
                </div>
            </div>

            <!-- Navegación y filtros -->
            <div class="flex flex-col md:flex-row justify-between gap-4">
                <div class="flex items-center space-x-4">
                    <button class="p-2 bg-gray-100 rounded-full hover:bg-gray-200" @click="cambiarFecha(-1)">
                        <IconChevronLeft class="w-5 h-5" :fontControlled="false"/>
                    </button>
                    <div class="flex items-center">
                        <span class="font-semibold first-letter:uppercase">
                            {{ vistaSemanal
                                ? `Semana del ${formatearFecha(fechasSemana[0])} al ${formatearFecha(fechasSemana[6])}`
                                : `${getDiaSemana(fechaActual)}, ${formatearFecha(fechaActual)}` }}
                        </span>
                    </div>
                    <button class="p-2 bg-gray-100 rounded-full hover:bg-gray-200" @click="cambiarFecha(1)">
                        <IconChevronRight class="w-5 h-5" :fontControlled="false"/>
                    </button>
                </div>

                <div class="flex flex-col sm:flex-row gap-4">
                    <div class="relative">
                        <IconSearch class="absolute left-2 top-2 icon-blue w-5 h-5" :fontControlled="false"/>
                        <input type="text" placeholder="Buscar paciente o tratamiento..."
                            class="pl-10 pr-4 py-2 rounded-lg w-full border border-[var(--primary-color)] bg-white outline-none focus:ring-1 focus:ring-[var(--primary-color)]" v-model="busqueda" />
                    </div>

                   
                  <select
                    v-if="['ASISTENTE', 'ADMINISTRADOR'].includes(rolNormalizado)"
                    class="px-4 py-2 border border-[var(--primary-color)] bg-white rounded-lg"
                    v-model="doctorFiltrado"
                  >
                    <option :value="null">Todos los doctores</option>
                    <option v-for="doc in doctores" :key="doc.id" :value="doc.id">
                     Dr(a). {{ doc.nombres }} {{ doc.apellidos }}
                    </option>
                  </select>

                </div>
            </div>
        </div>

        <!-- Contenido principal -->
        <div v-if="Object.keys(citasPorFecha).length > 0">
            <div v-for="(citasDia, fecha) in citasPorFecha" :key="fecha" class="mb-6">
                <h2 v-if="vistaSemanal" class="text-lg font-semibold mb-4 first-letter:uppercase text-gray-500">
                    {{ getDiaSemana(fecha) }}, {{ formatearFecha(fecha) }}
                </h2>

                <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                    <div v-for="cita in citasDia" :key="cita.id" class="bg-white rounded-lg shadow-md overflow-hidden">
                        <div class="bg-[var(--secondary-color)] text-white px-4 py-2 flex justify-between items-center">
                            <div class="flex items-center">
                                <IconClock class="w-4 h-4 mr-2" :fontControlled="false"/>
                                <span>{{ cita.hora }} ({{ cita.duracion }} min)</span>
                            </div>
                            <span class="text-sm bg-[var(--primary-color)] px-2 py-1 rounded">
                                {{ cita.areaNombre ?? 'Especialidad desconocida' }}
                            </span>
                        </div>

                        <div class="p-4">
                            <div class="mb-3">
                                <h3 class="font-bold text-lg">
                                    {{ cita.pacienteNombres }} {{ cita.pacienteApellidos }}
                                    </h3>
                                    <p class="text-sm">
                                    {{ cita.tratamientoNombre }}
                                    </p>
                            </div>

                            <div class="flex items-center text-sm">
                                <IconUser class="w-4 h-4 mr-2 text-[var(--primary-color)]" :fontControlled="false"/>
                                <span>{{ cita.usuarioNombres ?? 'Doctor desconocido' }}</span>                            
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Si no hay citas -->
        <div v-else class="bg-white rounded-lg shadow-md p-10 text-center">
            <IconList class="mx-auto mb-4 text-gray-400 w-12 h-12" :fontControlled="false"/>
            <h3 class="text-xl text-gray-800 mb-2 font-bold">No hay citas programadas</h3>
            <p class="text-gray-600 text-lg">No se encontraron citas para la fecha y filtros seleccionados.</p>
        </div>
    </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useUserStore } from '@/store/user'
import { useRouter } from 'vue-router'
import IconChevronLeft from '~/assets/icons/arrow-left.svg';
import IconChevronRight from '~/assets/icons/arrow-right.svg';
import IconClock from '~/assets/icons/clock.svg';
import IconUser from '~/assets/icons/user.svg';
import IconSearch from '~/assets/icons/search.svg';
import IconList from '~/assets/icons/list.svg';
import { format } from 'date-fns';
import { es } from 'date-fns/locale';

const userStore = useUserStore()
const router = useRouter()
const usuario = computed(() => userStore.user)
const rolNormalizado = computed(() => usuario.value?.rolNombre?.toUpperCase() || '')
const vistaSemanal = ref(false)
const doctores = ref([])


const obtenerDoctores = async () => {
  try {
    const token = localStorage.getItem('token')

    const res = await fetch('http://localhost:8080/api/usuarios/odontologos', {
      headers: {
        Authorization: `Bearer ${token}`
      }
    })

    if (!res.ok) throw new Error('Error al obtener doctores')

    const data = await res.json()
    doctores.value = data
    console.log('✅ Doctores cargados:', data)
  } catch (error) {
    console.error('❌ Error al cargar doctores:', error)
  }
}

function obtenerFechaEnLima() {
  const formatter = new Intl.DateTimeFormat('sv-SE', {
    timeZone: 'America/Lima',
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  });

  const parts = formatter.formatToParts(new Date());

  const year = parts.find(p => p.type === 'year').value;
  const month = parts.find(p => p.type === 'month').value;
  const day = parts.find(p => p.type === 'day').value;

  return `${year}-${month}-${day}`; // yyyy-MM-dd
}

const fechaActual = ref(obtenerFechaEnLima());


const doctorFiltrado = ref(null)
const busqueda = ref('')
const citas = ref([])



onMounted(() => {
  // Ejecutar al inicio
  obtenerCitas()
   obtenerDoctores()

  // Verifica cada minuto si cambió la fecha
  setInterval(() => {
    const nuevaFecha = obtenerFechaEnLima()
    if (fechaActual.value !== nuevaFecha) {
      fechaActual.value = nuevaFecha
      obtenerCitas()
    }
  }, 60000)
})

const obtenerCitas = async () => {
  try {
    const token = localStorage.getItem('token')

    const res = await fetch('http://localhost:8080/api/citas/agenda', {
      headers: {
        Authorization: `Bearer ${token}`
      }
    })

    if (!res.ok) throw new Error('Error al obtener las citas')

    const data = await res.json()
    console.log('✅ Citas obtenidas:', data)
    citas.value = data

  } catch (error) {
    console.error('❌ Error al cargar las citas:', error)
  }
}



const cambiarFecha = (inc) => {
  const dateParts = fechaActual.value.split('-') // yyyy-MM-dd

  // Usa T12:00:00 para evitar que el Date interprete UTC
  const date = new Date(`${dateParts[0]}-${dateParts[1]}-${dateParts[2]}T12:00:00`)

  date.setDate(date.getDate() + (vistaSemanal.value ? inc * 7 : inc))
  fechaActual.value = format(date, 'yyyy-MM-dd')
}


const fechasSemana = computed(() => {
  const fechaInicio = new Date(fechaActual.value + 'T12:00:00') // Aquí el fix

  const dia = fechaInicio.getDay() === 0 ? 6 : fechaInicio.getDay() - 1
  fechaInicio.setDate(fechaInicio.getDate() - dia)

  return Array.from({ length: 7 }, (_, i) => {
    const nuevaFecha = new Date(fechaInicio) // Esto está bien, ya que copia fechaInicio
    nuevaFecha.setDate(fechaInicio.getDate() + i)
    return format(nuevaFecha, 'yyyy-MM-dd')
  })
})


const citasFiltradas = computed(() => {
  if (!Array.isArray(citas.value)) {
    console.warn('⚠️ citas no es un array aún:', citas.value)
    return []
  }

  let result = citas.value.filter(c =>
    vistaSemanal.value ? fechasSemana.value.includes(c.fecha) : c.fecha === fechaActual.value
  )

  if (doctorFiltrado.value)
    result = result.filter(c => c.odontologoId === doctorFiltrado.value)

  if (busqueda.value.trim()) {
    const q = busqueda.value.toLowerCase()
    result = result.filter(c =>
      c.pacienteNombres?.toLowerCase().includes(q) ||
      c.tratamientoNombre?.toLowerCase().includes(q) ||
      c.odontologoNombre?.toLowerCase().includes(q) ||
      c.especialidad?.toLowerCase().includes(q)
    )
  }

  return result
})


const citasPorFecha = computed(() => {
    return citasFiltradas.value.reduce((acc, cita) => {
        if (!acc[cita.fecha]) acc[cita.fecha] = []
        acc[cita.fecha].push(cita)
        return acc
    }, {})
})



const formatearFecha = (fecha) =>
    format(new Date(fecha + 'T12:00:00'), 'dd MMMM yyyy', { locale: es })

const getDiaSemana = (fecha) =>
    format(new Date(fecha + 'T12:00:00'), 'EEEE', { locale: es })

// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Agenda | ' + APP_NAME;
const pageUrl = `${baseUrl}/agenda`;
const pageImage = `${baseUrl}/images/logo.webp`;

useHead({
    title: pageTitle,
    meta: [
        { property: 'og:title', content: pageTitle },
        { property: 'og:url', content: pageUrl },
        { property: 'og:image', content: pageImage },
        { name: 'twitter:card', content: 'summary_large_image' },
        { name: 'twitter:title', content: pageTitle },
        { name: 'twitter:image', content: pageImage },
    ],
    link: [
        { rel: 'canonical', href: pageUrl }
    ]
});
</script>