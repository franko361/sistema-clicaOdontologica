<template>
    <div class="px-6 py-4">
        <!-- Título -->
        <h1 class="text-xl font-bold text-center mb-4 text-[var(--primary-color)]">USUARIOS</h1>

        <!-- Fila de búsqueda y botón de agregar -->
        <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 mb-4">
            <!-- Input de búsqueda -->
            <div
                class="flex-1 flex items-center px-3 py-2 border border-[var(--primary-color)] rounded-lg bg-white shadow-md">
                <input type="text" placeholder="Buscar usuario..." class="flex-1 outline-none text-sm" v-model="busqueda" />
                <iconSearch class="w-5 h-5 icon-blue" :fontControlled="false" />
            </div>

            <!-- Botones -->
            <button @click="añadirUsuario"
                class="flex items-center gap-1 bg-[var(--primary-color)] font-bold text-[var(--background-color)] px-3 py-2 rounded-md text-sm shadow-md hover:bg-[#07294d]">
                <IconAdd class="w-5 h-5 icon-white" :fontControlled="false" />
                Agregar Nuevo Usuario
            </button>
        </div>

        <!-- Lista de usuarios -->
        <div class="grid gap-4">
            <div v-for="(usuario, index) in usuariosFiltrados" :key="index"
                class="bg-[var(--card-color)] shadow-md rounded-lg p-4 flex flex-col sm:flex-row sm:items-center sm:justify-between">
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Nombres:</p>
                    <p class="text-sm font-medium">{{ usuario.nombresCompletos }}</p>
                </div>

                <!-- Nombre de usuario -->
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Nombre de usuario:</p>
                    <p class="text-sm font-medium">{{ usuario.nomUser }}</p>
                </div>

                <!-- Rol de usuario -->
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Rol:</p>
                    <p class="text-sm font-medium">{{ usuario.rol }}</p>
                </div>

                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Teléfono:</p>
                    <p class="text-sm font-medium">{{ usuario.telefono }}</p>
                </div>

                <!-- Botones -->
                <div class="flex gap-4 justify-start sm:justify-end">
                    <button @click="editarUsuario(usuario.id)"
                        class="bg-[var(--primary-color)] hover:bg-[#07294d] rounded-xl p-2 shadow-md">
                        <iconEdit class="w-5 h-5 icon-white" :fontControlled="false" />
                    </button>
                    <button @click="eliminarUsuario(usuario.id)"
                        class="bg-[var(--text-primary)] hover:bg-gray-800 rounded-xl p-2 shadow-md">
                        <iconDelete class="w-5 h-5 icon-white" :fontControlled="false" />
                    </button>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import IconAdd from '~/assets/icons/add.svg'
import iconSearch from '~/assets/icons/search.svg'
import iconEdit from '~/assets/icons/edit-pen.svg'
import iconDelete from '~/assets/icons/delete.svg'

const router = useRouter()
const route = useRoute()
const userId = route.query.id

// Estado reactivo
const nombre = ref('')
const email = ref('')
const usuarios = ref([])
const busqueda = ref('');


const usuariosFiltrados = computed(() =>
  usuarios.value.filter(u =>
    u.nombresCompletos.toLowerCase().includes(busqueda.value.toLowerCase()) ||
    u.rol.toLowerCase().includes(busqueda.value.toLowerCase()) ||
    u.nomUser.toLowerCase().includes(busqueda.value.toLowerCase())
  )
);


const añadirUsuario = () => {
  router.push("/usuarios-form")
}

const editarUsuario = (id) => {
  router.push(`/usuarios-form?id=${id}`)
}

const eliminarUsuario = async (id) => { 
  const confirmado = window.confirm('¿Estás seguro de que deseas eliminar este usuario?');
  if (!confirmado) return;

  try {
    const token = localStorage.getItem('token');
    const response = await fetch(`http://localhost:8080/api/usuarios/${id}`, {
      method: 'DELETE',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) {
      const errorText = await response.text();
      if (response.status === 409) {
        alert(errorText); // Muestra el mensaje que viene del backend
      } else {
        alert("Error al eliminar usuario.");
      }
      throw new Error('Error al eliminar usuario');
    }

    console.log('Usuario eliminado');
    await cargarUsuarios();
  } catch (error) {
    console.error(error);
  }
};



const cargarUsuarios = async () => {
  try {
    const token = localStorage.getItem('token');
    const response = await fetch('http://localhost:8080/api/usuarios', {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) throw new Error('Error al cargar usuarios');
    const data = await response.json();

    usuarios.value = data.map(u => ({
      id: u.id,
      nombresCompletos: `${u.nombres} ${u.apellidos}`,
      nomUser: u.usuario,
      rol: u.rolNombre,
      telefono: u.telefono,
    }));
  } catch (error) {
    console.error(error);
  }
};


onMounted(() => {
  cargarUsuarios()
})

// Metadatos
import { APP_NAME } from '~/constants/general'

const config = useRuntimeConfig()
const baseUrl = config.public.baseUrl

const pageTitle = 'Usuarios | ' + APP_NAME
const pageUrl = `${baseUrl}/usuarios`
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
  link: [
    { rel: 'canonical', href: pageUrl }
  ]
})
</script>