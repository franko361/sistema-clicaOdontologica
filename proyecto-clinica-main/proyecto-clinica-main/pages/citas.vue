<template>
    <div class="px-6 py-4">
        <!-- Título -->
        <h1 class="text-xl font-bold text-center mb-4 text-[var(--primary-color)]">MIS CITAS</h1>

        <!-- Fila de búsqueda y botones -->
        <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 mb-4">
            <!-- Input de búsqueda -->
            <div
                class="flex-1 flex items-center px-3 py-2 border border-[var(--primary-color)] rounded-lg bg-white shadow-md">
                <input v-model="terminoBusqueda" type="text" placeholder="Buscar por paciente, tratamiento o fecha..." class="flex-1 outline-none text-sm" />
                <iconSearch class="w-5 h-5 icon-blue" :fontControlled="false" />
            </div>

            <!-- Botones -->
            <div class="flex gap-3 sm:gap-4 justify-end">
                <button @click="añadirCitas"
                    class="flex items-center gap-1 bg-[var(--primary-color)] font-bold text-[var(--background-color)] px-3 py-2 rounded-md text-sm shadow-md hover:bg-[#07294d]">
                    <IconAdd class="w-5 h-5 icon-white" :fontControlled="false" />
                    Añadir Nueva Cita
                </button>
          
            </div>
        </div>

        <!-- Lista de citas -->
        <div class="grid gap-4">
            <div v-for="(cita, index) in citasFiltradas"
                class="bg-[var(--card-color)] shadow-md rounded-lg p-4 flex flex-col sm:grid sm:grid-cols-4 sm:items-center sm:gap-4">
                <!-- Paciente -->
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Paciente:</p>
                    <p class="text-sm font-medium">{{ cita.pacienteNombres}}{{ cita.pacienteApellidos}}</p>
                </div>

                <!-- Tratamiento -->
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Tratamiento:</p>
                    <p class="text-sm font-medium">{{ cita.tratamientoNombre}}</p>
                </div>

                <!-- Fecha y hora -->
                <div class="mb-2 sm:mb-0">
                    <p class="text-xs font-bold">Fecha y hora:</p>
                    <p class="text-sm font-medium">{{ cita.fecha }} - {{ cita.hora }}</p>
                </div>

                <!-- Botones -->
                <div class="flex gap-3 justify-start sm:justify-end">
                    <button @click="editarCita(cita.id)"
                        class="bg-[var(--primary-color)] hover:bg-[#07294d] rounded-xl p-2 shadow-md">
                        <iconEdit class="w-5 h-5 icon-white" :fontControlled="false" />
                    </button>
                    <button @click="eliminarCita(cita.id)"
                        class="bg-[var(--text-primary)] hover:bg-gray-800 rounded-xl p-2 shadow-md">
                        <iconDelete class="w-5 h-5 icon-white" :fontControlled="false" />
                    </button>
                </div>
            </div>
        </div>
        <!-- Modal Filtros Cita -->
        <WidgetsModal v-if="isModalVisible" :showCloseButton="false" :isVisible="isModalVisible" @close="closeModal"
            :paddingContent="true" maxWidth="max-w-sm">
            <div class="flex justify-between items-center mb-4">
                <div class="text-md font-bold">FILTROS</div>
                <button @click="closeModal"><img src="/images/icons/close.svg" alt="close" class="h-5 w-5" /></button>
            </div>
            <div class="space-y-4 text-sm">
                <label class="flex justify-between items-center">
                    <span>Nombres</span>
                    <input type="checkbox" class="form-checkbox text-blue-700 w-4 h-4" checked />
                </label>
                <label class="flex justify-between items-center">
                    <span>Tratamiento</span>
                    <input type="checkbox" class="form-checkbox text-blue-700 w-4 h-4" />
                </label>
                <label class="flex justify-between items-center">
                    <span>Odontólogo</span>
                    <input type="checkbox" class="form-checkbox text-blue-700 w-4 h-4" />
                </label>
            </div>
        </WidgetsModal>
    </div>
</template>

<script setup>
import { useRouter } from 'vue-router';
import IconAdd from '~/assets/icons/add.svg';
import iconSearch from '~/assets/icons/search.svg';
import iconFilter from '~/assets/icons/filter.svg';
import iconEdit from '~/assets/icons/edit-pen.svg';
import iconDelete from '~/assets/icons/delete.svg';
import { ref, onMounted } from 'vue'
import { computed } from 'vue'



const router = useRouter();
const isModalVisible = ref(false);
const citas = ref([]);
const busqueda = ref('')
const terminoBusqueda = ref('');



const cargarCitas = async () => {
  try {
    const response = await fetch('http://localhost:8080/api/citas')
    if (!response.ok) throw new Error('Error al cargar citas')
    citas.value = await response.json()
  } catch (error) {
    console.error('Error al obtener citas:', error)
  }
}


const añadirCitas = () => {
    router.push("/citas-form");
}

const editarCita = (id) => {
    router.push(`/citas-form?id=${id}`);
}


const eliminarCita = async (id) => {
  if (!confirm('¿Estás seguro de eliminar esta cita?')) return;

  console.log('Eliminando cita con ID:', id);

  try {
    const token = localStorage.getItem('token');

    const response = await fetch(`http://localhost:8080/api/citas/${id}`, {
      method: 'DELETE',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) throw new Error('Error al eliminar cita');

    alert('Cita eliminada correctamente');
    await cargarCitasDTOs(); // refresca la lista después de eliminar
  } catch (error) {
    console.error('Error al eliminar cita:', error);
    alert('No se pudo eliminar la cita');
  }
};




const closeModal = () => {
    isModalVisible.value = false
}

onMounted(() => {
  cargarCitasDTOs();
});

const cargarCitasDTOs = async () => {
  try {
    const token = localStorage.getItem('token');

    const response = await fetch('http://localhost:8080/api/citas', {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      }
    });

    if (!response.ok) throw new Error('Error al obtener citas DTO');

    citas.value = await response.json();
  } catch (error) {
    console.error(error);
    alert('No se pudieron cargar las citas');
  }
};



const citasFiltradas = computed(() => {
  const termino = quitarTildes(terminoBusqueda.value.trim().toLowerCase());

  if (!termino) return citas.value;

  return citas.value.filter(cita => {
    const nombre = quitarTildes((cita.pacienteNombres || '').toLowerCase());
    const apellido = quitarTildes((cita.pacienteApellidos || '').toLowerCase());
    const tratamiento = quitarTildes((cita.tratamientoNombre || '').toLowerCase());
    const fecha = (cita.fecha || '').toLowerCase();

    return (
      nombre.includes(termino) ||
      apellido.includes(termino) ||
      tratamiento.includes(termino) ||
      fecha.includes(termino)
    );
  });
});

// Función para quitar tildes
function quitarTildes(texto) {
  return texto.normalize('NFD').replace(/[\u0300-\u036f]/g, '');
}


// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Citas | ' + APP_NAME;
const pageUrl = `${baseUrl}/citas`;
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
