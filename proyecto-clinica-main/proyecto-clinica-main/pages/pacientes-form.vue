<template>
  <div class="px-6 pb-4 mx-auto">
    <!-- Volver -->
    <div class="flex items-center text-[var(--secondary-color)] cursor-pointer mb-4"
      @click="$router.push('/pacientes')">
      <IconArrowLeft class="w-5 h-5 mr-1" :fontControlled="false" />
      <span class=" text-sm font-bold">Volver a Pacientes</span>
    </div>

    <!-- Título -->
    <h1 class="text-xl font-bold mb-4 text-[var(--primary-color)] uppercase">
      {{ esEdicion ? 'Editar Paciente' : 'Agregar Paciente' }}
    </h1>

    <!-- Nombres, apellidos y dni -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
      <div>
        <label class="block font-bold mb-1 text-sm">Nombres:</label>
        <input type="text"
        v-model="nombres"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="Nombres" required />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Apellidos:</label>
        <input type="text"
        v-model="apellidos"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="Apellidos" required />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">DNI:</label>
        <input type="text"
        v-model="dni"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="DNI" maxlength="8" minlength="8" required />
      </div>
    </div>

    <!-- Fecha de nacimiento, dirección y dni -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
      <div>
        <label class="block font-bold mb-1 text-sm">Fecha de nacimiento:</label>
        <input type="date"
        v-model="fechaNacimiento"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="12/12/12" required />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Dirección:</label>
        <input type="text"
        v-model="direccion"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="Dirección" />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Teléfono:</label>
        <input type="tel"
        v-model="telefono"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="999999999" maxlength="9" minlength="9" required />
      </div>
    </div>


    <!-- Nombres, apellidos y dni -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
      <div>
        <label class="block font-bold mb-1 text-sm">Correo electrónico:</label>
        <input type="email"
        v-model="correo"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="usuario@dominio.com" required />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Alergias:</label>
        <input type="text" v-model="alergias"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="Ej. penicilina, ibuprofeno" />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Grupo sanguíneo</label>
        <select v-model="grupoSanguineoSeleccionado"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm text-center outline-none focus:ring-1 focus:ring-[var(--primary-color)]">
          
          <option disabled value="">-Seleccionar tipo-</option>
          <option
            v-for="gsanguineo in listaGrupos"
            :key="gsanguineo.id"
            :value="gsanguineo.id"
          >
            {{ gsanguineo.tipo }}
          </option>
        </select>
      </div>

    </div>

    <!-- Botón Registrar/Guardar -->
    <div class="flex justify-center">
      <button @click="esEdicion ? guardarPaciente() : registrarPaciente()"
        class="bg-[var(--text-primary)] text-[var(--background-color)] font-bold px-10 py-2 rounded-lg max-w-xs text-sm shadow-md hover:bg-gray-800">
        {{ esEdicion ? 'GUARDAR' : 'REGISTRAR' }}
      </button>
    </div>

    <!-- Modal Confirmación -->
    <WidgetsModal v-if="isModalVisible" :showCloseButton="false" :isVisible="isModalVisible" @close="closeModal"
      :paddingContent="true" maxWidth="max-w-md">
      <div class="text-md font-bold my-6">{{ mensajeModal }}</div>
    </WidgetsModal>

    <!-- Modal Error -->
  </div>
</template>



<script setup async>
import { useRoute } from 'vue-router'
import { ref, onMounted, watchEffect  } from 'vue'
import { useRouter } from 'vue-router'
import { useFetch } from '#app'

// Iconos
import IconArrowLeft from '~/assets/icons/arrow-left-circle.svg'

// Router
const router = useRouter()
const isModalVisible = ref(false)
const listaGrupos = ref([])
const grupoSanguineoSeleccionado = ref('')
const route = useRoute()
const mensajeModal = ref('');
const token = localStorage.getItem('token');
const authHeaders = {
  'Authorization': `Bearer ${token}`
};

// definimos los campos del formulario
const nombres = ref('')
const apellidos = ref('')
const dni = ref('')
const fechaNacimiento = ref('')
const direccion = ref('')
const telefono = ref('')
const correo = ref('')
const alergias = ref('')
const esEdicion = ref(false);


const validarPacienteForm = () => {
  const errores = [];

  const reglas = [
    {
      campo: nombres.value,
      condicion: !nombres.value,
      mensaje: '⚠️ Nombres obligatorios'
    },
    {
      campo: apellidos.value,
      condicion: !apellidos.value,
      mensaje: '⚠️ Apellidos obligatorios'
    },
    {
      campo: dni.value,
      condicion: !/^\d{8}$/.test(dni.value),
      mensaje: '⚠️ DNI debe tener 8 dígitos numéricos'
    },
    {
      campo: fechaNacimiento.value,
      condicion: !fechaNacimiento.value,
      mensaje: '⚠️ Fecha de nacimiento obligatoria'
    },
    {
      campo: telefono.value,
      condicion: !/^\d{9}$/.test(telefono.value),
      mensaje: '⚠️ Teléfono debe tener 9 dígitos numéricos'
    },
    {
      campo: correo.value,
      condicion: !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(correo.value),
      mensaje: '⚠️ Correo electrónico inválido'
    },
    {
      campo: grupoSanguineoSeleccionado.value,
      condicion: !grupoSanguineoSeleccionado.value,
      mensaje: '⚠️ Selecciona un grupo sanguíneo'
    }
  ];

  reglas.forEach(regla => {
    if (regla.condicion) {
      errores.push(regla.mensaje);
    }
  });

  return errores;
};



onMounted(async () => { 
  const token = localStorage.getItem('token');
  const authHeaders = {
    'Authorization': `Bearer ${token}`
  };

  try {
    const resGrupos = await fetch('http://localhost:8080/api/gsanguineos', {
      headers: authHeaders
    });

    if (!resGrupos.ok) throw new Error('Error al cargar grupos sanguíneos');
    listaGrupos.value = await resGrupos.json();

    const id = route.query.id;
    if (!id) return;

    const resPaciente = await fetch(`http://localhost:8080/api/pacientes/${id}`, {
      headers: authHeaders
    });

    if (!resPaciente.ok) throw new Error('Paciente no encontrado');
    const paciente = await resPaciente.json();

    esEdicion.value = true;
    nombres.value = paciente.nombres;
    apellidos.value = paciente.apellidos;
    dni.value = paciente.dni;
    fechaNacimiento.value = paciente.fechaNacimiento;
    direccion.value = paciente.direccion;
    telefono.value = paciente.telefono;
    correo.value = paciente.correo;
    alergias.value = paciente.alergias;
    grupoSanguineoSeleccionado.value = paciente.grupoSanguineoId || '';
    
  } catch (err) {
    console.error('Error al cargar datos:', err);
  }
});




// Modales
const closeModal = () => {
  isModalVisible.value = false
}


const guardarPaciente = async () => {
  const errores = validarPacienteForm()
  if (errores.length > 0) {
    alert('Revisa los siguientes campos:\n\n' + errores.join('\n'))
    return
  }

  try {
    const token = localStorage.getItem('token')
    if (!token) {
      alert('No hay token válido. Inicia sesión nuevamente.')
      return
    }

    console.log("🔐 Token actual:", token)
  

    const response = await fetch(`http://localhost:8080/api/pacientes/${route.query.id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify({
        nombres: nombres.value,
        apellidos: apellidos.value,
        dni: dni.value,
        fechaNacimiento: fechaNacimiento.value,
        direccion: direccion.value,
        telefono: telefono.value,
        correo: correo.value,
        alergias: alergias.value,
        grupoSanguineoId: grupoSanguineoSeleccionado.value,
        activo: true
      })
    })

    if (!response.ok) throw new Error('Error al actualizar paciente')

    const text = await response.text()
    if (text) {
      const data = JSON.parse(text)
      console.log('Paciente actualizado:', data)
    }

    mensajeModal.value = 'Paciente actualizado correctamente'
    isModalVisible.value = true
    router.push("/pacientes")

  } catch (error) {
    alert('Error al guardar paciente')
    console.error(error)
  }
}




const registrarPaciente = async () => {
  const errores = validarPacienteForm()
  if (errores.length > 0) {
    alert('Revisa los siguientes campos:\n\n' + errores.join('\n'))
    return
  }

  try {
    const token = localStorage.getItem('token')
    if (!token) {
      alert('No hay token válido. Inicia sesión nuevamente.')
      return
    }

    const response = await fetch('http://localhost:8080/api/pacientes', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify({
        nombres: nombres.value,
        apellidos: apellidos.value,
        dni: dni.value,
        fechaNacimiento: fechaNacimiento.value,
        direccion: direccion.value,
        telefono: telefono.value,
        correo: correo.value,
        alergias: alergias.value,
        grupoSanguineoId: grupoSanguineoSeleccionado.value,
        activo: true
      })
    })

    if (!response.ok) throw new Error('Error al registrar paciente')

    const text = await response.text()
    if (text) {
      const data = JSON.parse(text)
      console.log('Paciente registrado:', data)
    }

    mensajeModal.value = 'Paciente creado correctamente'
    isModalVisible.value = true
    router.push("/pacientes")

  } catch (error) {
    alert('Error al registrar paciente')
    console.error(error)
  }
}


// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Formulario de pacientes | ' + APP_NAME;
const pageUrl = `${baseUrl}/pacientes-form`;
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