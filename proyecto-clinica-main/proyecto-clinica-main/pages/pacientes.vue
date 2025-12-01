<template>
    <div class="px-6 py-4">
        <!-- Título -->
        <h1 class="text-xl font-bold text-center mb-4 text-[var(--primary-color)]">PACIENTES</h1>

        <!-- Fila de búsqueda y botón de agregar -->
        <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 mb-4">
            <!-- Input de búsqueda -->
            <div
                class="flex-1 flex items-center px-3 py-2 border border-[var(--primary-color)] rounded-lg bg-white shadow-md">
                <input type="text" placeholder="Buscar paciente..." class="flex-1 outline-none text-sm" v-model="busqueda"/>
                <iconSearch class="w-5 h-5 icon-blue" :fontControlled="false" />
            </div>

            <!-- Botones -->
            <button @click="añadirPaciente"
                class="flex items-center gap-1 bg-[var(--primary-color)] font-bold text-[var(--background-color)] px-3 py-2 rounded-md text-sm shadow-md hover:bg-[#07294d]">
                <IconAdd class="w-5 h-5 icon-white" :fontControlled="false" />
                Agregar Nuevo Paciente
            </button>
        </div>

        <!-- Lista de pacientes -->
        <div class="grid gap-4">
            <div v-for="(paciente, index) in pacientesFiltrados" :key="index"
                class="bg-[var(--card-color)] shadow-md rounded-lg p-4 flex flex-col sm:flex-row sm:items-center sm:justify-between">
                <!-- Paciente -->
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Nombres:</p>
                    <p class="text-sm font-medium">{{ paciente.nombresCompletos}}</p>
                </div>

                <div class="mb-2 sm:mb-0">
                  <p class="text-xs font-bold">DNI:</p>
                  <p class="text-sm font-medium">{{ paciente.dni }}</p>
                </div>

                <div class="mb-2 sm:mb-0">
                  <p class="text-xs font-bold">FechaNacimiento:</p>
                  <p class="text-sm font-medium">{{ paciente.fechaNacimiento }}</p>
                </div>

                <div class="mb-2 sm:mb-0">
                  <p class="text-xs font-bold">Teléfono:</p>
                  <p class="text-sm font-medium">{{ paciente.telefono }}</p>
                </div>

                <div class="mb-2 sm:mb-0">
                  <p class="text-xs font-bold">Alergias:</p>
                  <p class="text-sm font-medium">
                  {{ paciente.alergias || 'No registradas' }}
                  </p>
                </div>


                <!-- Botones -->
                <!-- Botones, protegidos por rol -->
              <div v-if="rol" class="flex gap-3 justify-start sm:justify-end">
                <!-- Botón Historial Clínico: solo para ADMINISTRADOR y ODONTOLOGO -->
                <button
                  v-if="['ADMINISTRADOR', 'ODONTOLOGO'].includes(rol)"
                  @click="verHistorial(paciente.id)"
                  class="flex items-center gap-1 bg-[var(--secondary-color)] font-bold text-[var(--background-color)] px-5 py-2 rounded-md text-sm shadow-md"
                >
                  Historial Clínico
                </button>

                <!-- Botón editar: solo para ADMINISTRADOR y ASISTENTE -->
                <button
                  v-if="['ADMINISTRADOR', 'ASISTENTE'].includes(rol)"
                  @click="editarPaciente(paciente.id)"
                  class="bg-[var(--primary-color)] hover:bg-[#07294d] rounded-xl p-2 shadow-md"
                >
                  <iconEdit class="w-5 h-5 icon-white" :fontControlled="false" />
                </button>

                <!-- Botón eliminar: solo para ADMINISTRADOR y ASISTENTE -->
                <button
                  v-if="['ADMINISTRADOR', 'ASISTENTE'].includes(rol)"
                  @click="desactivarPaciente(paciente.id)"
                  class="bg-[var(--text-primary)] hover:bg-gray-800 rounded-xl p-2 shadow-md"
                >
                  <iconDelete class="w-5 h-5 icon-white" :fontControlled="false" />
                </button>
              </div>
            </div>
        </div>
    </div>
</template>

<script setup>

console.log('🧪 pacientes.vue cargado')

definePageMeta({
  key: route => route.path
})


import { ref, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import IconAdd from '~/assets/icons/add.svg'
import iconSearch from '~/assets/icons/search.svg'
import iconEdit from '~/assets/icons/edit-pen.svg'
import iconDelete from '~/assets/icons/delete.svg'
import { jwtDecode } from 'jwt-decode'



const router = useRouter()
const route = useRoute()

// Estado reactivo para la lista de pacientes
const pacientes = ref([])
const busqueda = ref('')
const rol = ref('')

const pacientesFiltrados = computed(() => {
  if (!busqueda.value.trim()) return pacientes.value;
  return pacientes.value.filter(u =>
    u.nombresCompletos.toLowerCase().includes(busqueda.value.toLowerCase()) ||
    u.alergias.toLowerCase().includes(busqueda.value.toLowerCase()) ||
    u.fechaNacimiento.toLowerCase().includes(busqueda.value.toLowerCase())
  );
});



// Navegar a formulario para agregar nuevo paciente
const añadirPaciente = () => {
  router.push("/pacientes-form")
}


// Navegar a formulario para editar paciente, enviando id por query
const editarPaciente = (id) => {
  router.push({ path: '/pacientes-form', query: { id } });
};


// Cargar la lista de pacientes desde API
const cargarPacientes = async () => {
  console.log('📡 Ejecutando cargarPacientes()') 
  try {
    const token = localStorage.getItem('token');
    const res = await fetch('http://localhost:8080/api/pacientes', {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      },
    });

    if (!res.ok) throw new Error('Error al cargar pacientes');
    const data = await res.json();

    pacientes.value = data.map(u => ({
      id: u.id,
      nombresCompletos: `${u.nombres} ${u.apellidos}`,
      dni: u.dni,
      fechaNacimiento: u.fechaNacimiento,
      telefono: u.telefono,
      alergias: u.alergias,
    }));
  } catch (error) {
    console.error('Error al cargar pacientes:', error);
  }
};




const desactivarPaciente = async (id) => {
  const confirmado = confirm("¿Estás seguro de que deseas eliminar este paciente?");
  if (!confirmado) return;

  try {
    const token = localStorage.getItem('token');

    const res = await fetch(`http://localhost:8080/api/pacientes/${id}`, {
      method: 'DELETE', // el backend interpreta DELETE como desactivar
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      },
    });

    if (!res.ok) throw new Error('Error al desactivar paciente');

    alert('Paciente eliminado correctamente');
    await cargarPacientes(); // refresca la lista
  } catch (error) {
    console.error('Error al desactivar paciente:', error);
    alert('No se pudo desactivar el paciente');
  }
};


// Cargar pacientes cuando el componente se monte
onMounted(() => {
  const token = localStorage.getItem('token')
  if (token) {
    const decoded = jwtDecode(token)
    console.log('📦 Token decodificado:', decoded)

    rol.value = decoded.rol
      .toUpperCase()
      .normalize('NFD') // separa acentos
      .replace(/[\u0300-\u036f]/g, '') // elimina los acentos
  }

  cargarPacientes()
})


const verHistorial = (idPaciente) => {
  router.push(`/historial-clinico?id=${idPaciente}`)
}


// Metadatos (opcional)
import { APP_NAME } from '~/constants/general'
const config = useRuntimeConfig()
const baseUrl = config.public.baseUrl

const pageTitle = 'Pacientes | ' + APP_NAME
const pageUrl = `${baseUrl}/pacientes`
const pageImage = `${baseUrl}/images/logo.webp`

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
  link: [{ rel: 'canonical', href: pageUrl }],
})
</script>