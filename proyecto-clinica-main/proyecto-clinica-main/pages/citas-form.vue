<template>
  <div class="px-6 pb-4 mx-auto">

    <!-- Volver -->
    <div class="flex items-center text-[var(--secondary-color)] cursor-pointer mb-4" @click="$router.push('/citas')">
      <IconArrowLeft class="w-5 h-5 mr-1" :fontControlled="false" />
      <span class=" text-sm font-bold">Volver a Citas</span>
    </div>

    <!-- Título -->
    <h1 class="text-xl font-bold mb-4 text-[var(--primary-color)] uppercase">
      {{ esEdicion ? 'Editar Cita' : 'Agregar Nueva Cita' }}
    </h1>

    <!-- Búsqueda de paciente y botón agregar -->
    <div class="flex flex-col md:flex-row md:items-center md:space-x-4 mb-4 w-full">
      <div ref="contenedorBusquedaRef"
        class="w-full relative border border-[var(--primary-color)] rounded-lg bg-white shadow-md mb-2 md:mb-0">
        <input v-model="busquedaPaciente" placeholder="Buscar paciente..."
          class="w-full outline-none text-sm px-3 py-2" />
        <iconSearch class="w-5 h-5 absolute right-3 top-1/2 transform -translate-y-1/2 pointer-events-none icon-blue"
          :fontControlled="false" />
        <ul v-if="pacientesFiltrados.length"
          class="border border-[var(--primary-color)] rounded-md mt-2 bg-white z-10 absolute w-full text-sm">
          <li v-for="paciente in pacientesFiltrados" :key="paciente.id" @click="seleccionarPaciente(paciente)"
            class="p-2 hover:bg-gray-100 cursor-pointer">
            {{ paciente.nombres }} {{ paciente.apellidos }}
          </li>
        </ul>
      </div>

      <button @click="$router.push('/pacientes-form')"
        class="w-full md:w-xs flex items-center justify-center gap-1 bg-[var(--primary-color)] font-bold text-[var(--background-color)] px-3 py-[9px] rounded-md text-sm shadow-md hover:bg-[#07294d]">
        <IconAdd class="w-5 h-5 icon-white" :fontControlled="false" />
        Agregar Paciente
      </button>
    </div>

    <!-- Info del paciente seleccionado -->
    <div v-if="pacienteSeleccionado" class="mb-4">
      <label class="block font-bold mb-1 text-sm">Nombre completo del paciente:</label>
      <input type="text" :value="pacienteSeleccionado.nombres+' '+ pacienteSeleccionado.apellidos" disabled
        class="w-full border border-[var(--primary-color)] rounded-lg px-3 py-2 bg-gray-100 text-sm" />
    </div>

    <!-- Fecha, hora y mensaje -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
      <div>
        <label class="block font-bold mb-1 text-sm">Fecha de la cita:</label>
        <div class="relative">
          <input type="text" readonly @click="isModalFechaVisible = true"
            :value="textoFechaSeleccionada || '-Seleccionar-'"
            class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm cursor-pointer pr-10 text-center" />
          <svg
            class="absolute right-3 top-1/2 transform -translate-y-1/2 w-4 h-4 text-[var(--primary-color)] pointer-events-none"
            fill="currentColor" viewBox="0 0 20 20">
            <path fill-rule="evenodd"
              d="M5.23 7.21a.75.75 0 011.06.02L10 10.939l3.71-3.71a.75.75 0 111.06 1.06l-4.24 4.24a.75.75 0 01-1.06 0L5.21 8.29a.75.75 0 01.02-1.06z"
              clip-rule="evenodd" />
          </svg>
        </div>
      </div>
      <div>
        <label class="block font-semibold mb-1 text-sm">Hora de la cita:</label>
        <div class="relative">
          <input type="text" readonly @click="isModalHoraVisible = true" :value="textoHoraSeleccionada || '00:00'"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm cursor-pointer pr-10 text-center" />
          <svg
            class="absolute right-3 top-1/2 transform -translate-y-1/2 w-4 h-4 text-[var(--primary-color)] pointer-events-none"
            fill="currentColor" viewBox="0 0 20 20">
            <path fill-rule="evenodd"
              d="M5.23 7.21a.75.75 0 011.06.02L10 10.939l3.71-3.71a.75.75 0 111.06 1.06l-4.24 4.24a.75.75 0 01-1.06 0L5.21 8.29a.75.75 0 01.02-1.06z"
              clip-rule="evenodd" />
          </svg>
        </div>
      </div>
      <div v-if="mostrarMensajeNoDisponible">
        <label class="block font-bold mb-2 text-transparent text-sm">.</label>
        <div class="text-red-600 text-sm text-center">No hay cita disponible en ese horario</div>
      </div>
    </div>

    <!-- Odontólogo, Especialidad, Tratamiento -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
          <div v-if="listaOdontologos.length > 0">
            <label class="block font-bold mb-1 text-sm">Odontólogo disponible</label>
            <select v-model="odontologoSeleccionado"
              class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm text-center">
              <option disabled value="">-Seleccionar odontólogo-</option>
              <option
                v-for="odontologo in listaOdontologos"
                :key="odontologo.id"
                :value="odontologo"
              >
                Dr(a). {{ odontologo.nombres }} {{ odontologo.apellidos }}
              </option>
            </select>
          </div>

          <p v-else class="text-sm text-red-500 italic mt-2">
            No hay odontólogos disponibles.
          </p>
      <div>
        <label class="block font-bold mb-1 text-sm">Especialidad:</label>
        <select v-model="areaSeleccionada"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm text-center">
          <option disabled value="">-Seleccionar especialidad-</option>
          <option v-for="area in listaAreas" :key="area.id" :value="area">
            {{ area.nombre }}
          </option>
        </select>
      </div>
      <div> 
  <label class="block font-bold mb-1 text-sm">Tratamiento:</label>
  <select
    v-model="tratamientoSeleccionado"
    class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm text-center cursor-pointer"
  >
    <option disabled value="">-Seleccionar tratamiento-</option>
    <option
      v-for="tratamiento in tratamientos"
      :key="tratamiento.id"
      :value="tratamiento"
    >
      {{ tratamiento.nombre }}
    </option>
  </select>
</div>


    <!-- Botón Registrar/Guardar -->
    <div class="flex justify-center">
      <button @click="esEdicion ? guardarCita() : registrarCita()"
        class="bg-[var(--text-primary)] text-[var(--background-color)] font-bold px-10 py-2 rounded-lg max-w-xs text-sm shadow-md hover:bg-gray-800">
        {{ esEdicion ? 'GUARDAR' : 'REGISTRAR' }}
      </button>
    </div>

    <!-- Modal Fecha -->
    <WidgetsModal v-if="isModalFechaVisible" :showCloseButton="false" :isVisible="isModalFechaVisible"
      @close="closeModalFecha" :paddingContent="true" maxWidth="max-w-md">
      <div class="flex justify-between items-center mb-4">
        <div class="text-md font-bold">Selecciona el día</div>
        <button @click="closeModalFecha"><img src="/images/icons/close.svg" alt="close" class="h-5 w-5" /></button>
      </div>
      <div class="max-h-64 overflow-y-auto custom-scrollbar pr-1">
        <div v-for="(fecha, index) in proximasFechas" :key="index" @click="seleccionarFecha(fecha)" :class="[
          'cursor-pointer py-2 px-4 rounded-md mb-1 hover:bg-blue-100',
          fechaSeleccionada?.fechaCorta === fecha.fechaCorta ? 'bg-blue-200 font-bold' : 'bg-[var(--background-color)]'
        ]">
          {{ fecha.fechaLarga }}
        </div>
      </div>

      <!-- Botón Confirmar -->
      <div class="mt-4 flex justify-center">
        <button @click="confirmarFecha"
          class="bg-[var(--accent-color)] px-8 py-2 rounded-lg shadow-md font-semibold hover:bg-[var(--accent-color3)]">
          Confirmar
        </button>
      </div>
    </WidgetsModal>

    <!-- Modal Hora -->
<WidgetsModal
  v-if="isModalHoraVisible"
  :showCloseButton="false"
  :isVisible="isModalHoraVisible"
  @close="closeModalHora"
  :paddingContent="true"
  maxWidth="max-w-md"
>
  <!-- Título -->
  <div class="flex justify-between items-center mb-4">
    <div class="text-md font-bold">Selecciona la hora</div>
    <button @click="closeModalHora">
      <img src="/images/icons/close.svg" alt="close" class="h-5 w-5" />
    </button>
  </div>

  <!-- Selector de hora y minutos (alineados y con scroll) -->
  <div class="flex justify-center gap-4 mb-6">
    <!-- Horas -->
    <div class="flex flex-col items-center">
      <div class="overflow-y-auto h-32 w-12 custom-scrollbar text-center" ref="scrollHoras">
        <div
          v-for="h in horasLaborales"
          :key="h"
          :class="['py-2 text-lg cursor-pointer', h === horaSeleccionada ? 'font-bold text-black' : 'text-gray-400']"
          @click="seleccionarHora(h)"
        >
          {{ String(h).padStart(2, '0') }}
        </div>
      </div>
    </div>

    <!-- Separador -->
    <div class="flex items-center font-bold text-lg">:</div>

    <!-- Minutos -->
    <div class="flex flex-col items-center">
      <div class="overflow-y-auto h-32 w-12 custom-scrollbar text-center" ref="scrollMinutos">
        <div
          v-for="m in [0, 15, 30, 45]"
          :key="m"
          :class="['py-2 text-lg cursor-pointer', m === minutoSeleccionado ? 'font-bold text-black' : 'text-gray-400']"
          @click="seleccionarMinuto(m)"
        >
          {{ String(m).padStart(2, '0') }}
        </div>
      </div>
    </div>
  </div>

  <!-- Botones -->
  <div class="flex justify-between px-6">
    <button @click="closeModalHora" class="text-sm font-bold text-[var(--primary-color)]">CANCELAR</button>
    <button @click="confirmarHora" class="text-sm font-bold text-[var(--primary-color)]">ACEPTAR</button>
  </div>
</WidgetsModal>

<!-- Cierre del contenido principal -->
</div>
  </div>
</template>




<script setup>
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'
import { format, addDays } from 'date-fns'
import { es } from 'date-fns/locale'
import { useRouter } from 'vue-router'
import { useRoute } from 'vue-router';


// Iconos
import IconArrowLeft from '~/assets/icons/arrow-left-circle.svg'
import iconSearch from '~/assets/icons/search.svg'
import IconAdd from '~/assets/icons/add.svg'

// Router
const router = useRouter()
const horasLaborales = [8, 9, 10, 11, 12, 13, 14, 15, 16, 17] // 8 AM a 5 PM

// Estado reactivo
const listaPacientes = ref([])
const pacientesFiltrados = ref([])
const busquedaPaciente = ref('')
const pacienteSeleccionado = ref(null)
const contenedorBusquedaRef = ref(null)
const route = useRoute();
const citaId = route.query.id;
const areaId = ref('');
const tratamientoId = ref('');
const mostrarMensajeNoDisponible = ref(false)


const validarCitaForm = () => {
  const errores = [];

  if (!pacienteSeleccionado) errores.push('⚠️ Debes seleccionar un paciente');

  if (!fechaSeleccionada) errores.push('⚠️ Selecciona una fecha para la cita');

  if (!horaSeleccionada || minutoSeleccionado === null || minutoSeleccionado === undefined) {
    errores.push('⚠️ Selecciona una hora válida');
  }

  if (!odontologoSeleccionado) errores.push('⚠️ Debes seleccionar un odontólogo');

 

  return errores;
};


// Carga de pacientes
const cargarPacientes = async () => {
  try {
    const token = localStorage.getItem('token')
    const response = await fetch('http://localhost:8080/api/pacientes', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
    if (!response.ok) throw new Error('Error al cargar pacientes')
    listaPacientes.value = await response.json()
    pacientesFiltrados.value = listaPacientes.value
  } catch (error) {
    console.error('Error al cargar pacientes:', error)
  }
}


// Filtrado de pacientes para citas-form
const normalizar = (texto) =>
  texto?.normalize("NFD").replace(/[\u0300-\u036f]/g, "").toLowerCase()

watch(busquedaPaciente, (valor) => {
  if (!valor) {
    pacientesFiltrados.value = []
  } else {
    const termino = normalizar(valor)
    pacientesFiltrados.value = listaPacientes.value.filter(p => {
      const nombre = normalizar(p.nombres)
      const apellidos = normalizar(p.apellidos)
      const dni = p.dni?.toLowerCase() || ''
      return (
        nombre.includes(termino) ||
        apellidos.includes(termino) ||
        dni.includes(termino)
      )
    })
  }
})


const seleccionarPaciente = (paciente) => {
  pacienteSeleccionado.value = paciente
  busquedaPaciente.value = paciente.nombres + ' ' + paciente.apellidos
  pacientesFiltrados.value = [] // Opcional: oculta la lista tras seleccionar
}

// Especialidades (áreas)
const listaAreas = ref([])
const areaSeleccionada = ref(null)

const cargarAreas = async () => {
  try {
    const token = localStorage.getItem('token')
    const response = await fetch('http://localhost:8080/api/areas', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
    if (!response.ok) throw new Error('Error al cargar áreas')
    listaAreas.value = await response.json()
  } catch (error) {
    console.error('Error cargando áreas:', error)
  }
}

// Tratamientos
const tratamientos = ref([])
const tratamientoSeleccionado = ref(null)

const cargarTratamientos = async () => {
  try {
    const token = localStorage.getItem('token')
    const response = await fetch('http://localhost:8080/api/tratamientos', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
    if (!response.ok) throw new Error('Error al cargar tratamientos')
    tratamientos.value = await response.json()
  } catch (error) {
    console.error('Error cargando tratamientos:', error)
  }
}

// Fecha y hora
const isModalFechaVisible = ref(false)
const isModalHoraVisible = ref(false)
const fechaSeleccionada = ref(null)
const horaSeleccionada = ref(15)
const minutoSeleccionado = ref(0)
const horaRef = ref(null)
const minutoRef = ref(null)

const textoFechaSeleccionada = computed(() =>
  fechaSeleccionada.value ? fechaSeleccionada.value.fechaLarga : 'Seleccione una fecha'
)

const textoHoraSeleccionada = computed(() =>
  horaSeleccionada.value !== null && minutoSeleccionado.value !== null
    ? `${String(horaSeleccionada.value).padStart(2, '0')}:${String(minutoSeleccionado.value).padStart(2, '0')}`
    : 'Seleccione una hora'
)

const seleccionarFecha = (fecha) => {
  fechaSeleccionada.value = fecha;
};

const confirmarFecha = () => {
  if (fechaSeleccionada.value) isModalFechaVisible.value = false;
};

const seleccionarHora = (hora) => {
  horaSeleccionada.value = hora;
};

const seleccionarMinuto = (minuto) => {
  minutoSeleccionado.value = minuto;
};

const confirmarHora = () => {
  if (horaSeleccionada.value !== null && minutoSeleccionado.value !== null) {
    isModalHoraVisible.value = false;
  }
};

const proximasFechas = ref([])

const generarFechas = () => {
  let fecha = new Date()
  const fechas = []

  while (fechas.length < 7) {
    if (fecha.getDay() !== 0) { // Excluir domingos (0 = domingo)
      fechas.push({
        fecha: new Date(fecha),
        fechaLarga: format(fecha, "EEEE d 'de' MMMM 'del' yyyy", { locale: es }),
        fechaCorta: format(fecha, 'yyyy-MM-dd')
      })
    }
    fecha = addDays(fecha, 1)
  }

  proximasFechas.value = fechas
}


// Odontólogos
const listaOdontologos = ref([])
const odontologoSeleccionado = ref(null)

const cargarOdontologos = async () => {
  try {
    const token = localStorage.getItem('token');
    const response = await fetch('http://localhost:8080/api/usuarios/odontologos', {
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });

    if (!response.ok) throw new Error('Error al cargar odontólogos');

    listaOdontologos.value = await response.json();
  } catch (error) {
    console.error('Error cargando odontólogos:', error);
  }
};


const cita = ref({
  pacienteId: null,
  odontologoId: null,
  tratamientoId: null,
  fecha: '',
  hora: ''
})

// Esto te ayuda a saber si estás editando o registrando una nueva
const esEdicion = ref(false)


const registrarCita = async () => {
  const errores = validarCitaForm();
  if (errores.length > 0) {
    alert('Corrige estos campos:\n\n' + errores.join('\n'));
    return;
  }

  const citaPayload = {
    pacienteId: pacienteSeleccionado.value.id,
    usuarioId: odontologoSeleccionado.value.id,
    tratamientoId: tratamientoSeleccionado.value.id,
    areaId: areaSeleccionada.value.id,
    fecha: fechaSeleccionada.value.fechaCorta,
    hora: `${String(horaSeleccionada.value).padStart(2, '0')}:${String(minutoSeleccionado.value).padStart(2, '0')}`
  };

  console.log('Payload enviado:', JSON.stringify(citaPayload, null, 2));

  try {
    const token = localStorage.getItem('token');
    const response = await fetch('http://localhost:8080/api/citas', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify(citaPayload)
    });

    if (!response.ok) {
      const errorText = await response.text();
      console.error('Error backend:', errorText);
      throw new Error('Error al registrar cita');
    }

    alert('✅ Cita registrada con éxito');
    router.push('/citas');
  } catch (error) {
    console.error(error);
    alert('❌ Error al registrar la cita');
  }
};



const guardarCita = async () => {
  const errores = validarCitaForm();
  if (errores.length > 0) {
    alert('Corrige estos campos:\n\n' + errores.join('\n'));
    return;
  }

  const citaPayload = {
    id: cita.value.id,
    pacienteId: pacienteSeleccionado.value.id,
    usuarioId: odontologoSeleccionado.value.id,
    tratamientoId: tratamientoSeleccionado.value.id,
    areaId: areaSeleccionada.value.id,
    fecha: fechaSeleccionada.value.fechaCorta,
    hora: `${String(horaSeleccionada.value).padStart(2, '0')}:${String(minutoSeleccionado.value).padStart(2, '0')}`
  };

  console.log('Payload enviado:', JSON.stringify(citaPayload, null, 2));

  try {
    const token = localStorage.getItem('token');
    const response = await fetch(`http://localhost:8080/api/citas/${cita.value.id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify(citaPayload)
    });

    if (!response.ok) {
      const errorText = await response.text();
      console.error('Error backend:', errorText);
      throw new Error('Error al actualizar cita');
    }

    alert('✅ Cita actualizada correctamente');
    router.push('/citas');
  } catch (error) {
    console.error(error);
    alert('❌ Error al guardar la cita');
  }
};



// Event Listeners
const manejarClickFuera = (e) => {
  if (contenedorBusquedaRef.value && !contenedorBusquedaRef.value.contains(e.target)) {
    pacientesFiltrados.value = []
  }
}


// Inicialización
onMounted(async () => {
  generarFechas()

  try {
    await Promise.all([
      cargarPacientes(),
      cargarAreas(),
      cargarTratamientos(),
      cargarOdontologos()
    ])
  } catch (error) {
    console.error('Error cargando datos iniciales:', error)
    alert('No se pudieron cargar los datos necesarios')
    return
  }

  document.addEventListener('click', manejarClickFuera)

  // Scroll inicial para selectores de hora
  if (horaRef.value) {
    horaRef.value.scrollTop = horaSeleccionada.value * 48
  }

  // Cargar cita si es edición
  if (citaId) {
    esEdicion.value = true
    try {
      const token = localStorage.getItem('token')
      const res = await fetch(`http://localhost:8080/api/citas/${citaId}`, {
        headers: {
          'Authorization': `Bearer ${token}`
        }
      })

      if (!res.ok) throw new Error('No se pudo cargar la cita')

      const data = await res.json()
      cita.value = data

      // Prellenar selects
      pacienteSeleccionado.value = listaPacientes.value.find(p => p.id === data.pacienteId)
      if (pacienteSeleccionado.value) {
        busquedaPaciente.value = `${pacienteSeleccionado.value.nombres} ${pacienteSeleccionado.value.apellidos}`
      }

      odontologoSeleccionado.value = listaOdontologos.value.find(u => u.id === data.usuarioId)
      tratamientoSeleccionado.value = tratamientos.value.find(t => t.id === data.tratamientoId)
      areaSeleccionada.value = listaAreas.value.find(a => a.id === data.areaId)

      fechaSeleccionada.value = {
        fechaCorta: data.fecha,
        fechaLarga: format(new Date(data.fecha), "EEEE d 'de' MMMM 'del' yyyy", { locale: es })
      }

      if (data.hora) {
        const [hora, minuto] = data.hora.split(':')
        horaSeleccionada.value = parseInt(hora)
        minutoSeleccionado.value = parseInt(minuto)
      }

    } catch (error) {
      console.error('Error al cargar cita existente:', error)
      alert('Error al cargar datos para editar')
    }
  }
})


onBeforeUnmount(() => {
  document.removeEventListener('click', manejarClickFuera)
})

// SEO
useHead({
  title: 'Formulario de citas',
  meta: [
    { name: 'description', content: 'Formulario para agendar citas médicas' }
  ]
})
</script>