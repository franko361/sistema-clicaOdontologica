<template>
    <div class="px-6 py-4 mx-auto text-sm">
        <div>
            <h1 class="text-xl font-bold text-center mb-4 text-[var(--primary-color)] uppercase">Gestión de
                Especialidades</h1>

            <!-- Controls -->
            <div class="mb-4">
                <div class="flex flex-col md:flex-row gap-5 items-center mb-5">
                    <div class="flex-1 min-w-64 relative">
                        <iconSearch class="absolute left-4 top-1/2 transform -translate-y-1/2 w-5 h-5 icon-blue"
                            :fontControlled="false" />
                        <input v-model="searchTerm" type="text"
                            class="w-full pl-12 pr-5 py-2 border border-[var(--primary-color)] rounded-lg bg-white outline-none transition-all duration-300 focus:ring-1 focus:ring-[var(--primary-color)] focus:shadow-lg focus:shadow-gray-200"
                            placeholder="Buscar especialidades o tratamientos..." />
                    </div>
                    <select v-model="filter"
                        class="px-5 py-2 border border-[var(--primary-color)] rounded-lg bg-white outline-none cursor-pointer">
                        <option value="all">Todas las especialidades</option>
                        <option value="with-treatments">Con tratamientos</option>
                        <option value="without-treatments">Sin tratamientos</option>
                    </select>
                    <button @click="openSpecialtyModal()"
                        class="flex items-center gap-1 bg-[var(--primary-color)] font-bold text-[var(--background-color)] px-3 py-2 rounded-lg transition-all duration-300 shadow-md hover:bg-[#07294d] hover:-translate-y-1 hover:shadow-gray-300">
                        <IconAdd class="w-5 h-5 icon-white" :fontControlled="false" />
                        Nueva Especialidad
                    </button>
                </div>
            </div>

            <!-- Specialties Grid -->
            <div v-if="filteredSpecialties.length === 0" class="text-center text-white text-lg mt-12">
                No se encontraron especialidades que coincidan con tu búsqueda
            </div>
            <div v-else class="grid grid-cols-1 lg:grid-cols-2 xl:grid-cols-3 gap-6">
                <div v-for="specialty in filteredSpecialties" :key="specialty.id"
                    class="bg-white backdrop-blur-lg rounded-lg p-4 shadow-lg transition-all duration-300 hover:-translate-y-2 hover:shadow-xl">
                    <!-- Specialty Header -->
                    <div class="flex justify-between items-start mb-4">
                        <div>
                            <div class="text-lg font-bold mb-1">
                                {{ specialty.name }}
                            </div>
                            <div class="leading-relaxed">
                                {{ specialty.description }}
                            </div>
                        </div>
                    </div>

                    <!-- Specialty Actions -->
                    <div class="flex gap-3 mb-4">
                        <button @click="openSpecialtyModal(specialty.id)"
                            class="px-4 py-2 bg-[var(--primary-color)] rounded-lg font-bold text-white transition-all duration-300 hover:bg-[#07294d] flex items-center gap-1">
                            <iconEdit class="w-5 h-5 icon-white" :fontControlled="false" />
                            Editar
                        </button>
                        <button @click="deleteSpecialty(specialty.id)"
                            class="px-4 py-2 bg-[var(--text-primary)] text-white rounded-lg font-bold transition-all duration-300 hover:bg-gray-800 flex items-center gap-1">
                            <iconDelete class="w-5 h-5 icon-white" :fontControlled="false" />
                            Eliminar
                        </button>
                    </div>

                    <!-- Treatments Section -->
                    <div class="border-t-2 border-[var(--background-color)] pt-4">
                        <div class="flex justify-between items-center mb-4">
                            <div class="text-lg font-bold">
                                Tratamientos ({{ (specialty.treatments ?? []).length }})
                            </div>
                            <button @click="openTreatmentModal(specialty.id)"
                                class="px-4 py-2 bg-[var(--secondary-color)] text-white rounded-lg font-bold transition-all duration-300 hover:bg-[var(--tertiary-color)] flex items-center gap-1">
                                <IconAdd class="w-5 h-5 icon-white" :fontControlled="false" />
                                Agregar
                            </button>
                        </div>

                        <p v-if="(specialty.treatments ?? []).length === 0" class="text-gray-500 italic">
                            No hay tratamientos registrados
                        </p>
                        <div v-else class="space-y-3">
                            <div v-for="treatment in (specialty.treatments ?? [])" :key="treatment.id"
                                class="bg-gray-50 rounded-lg p-4 border-l-4 border-[var(--secondary-color)]">
                                <div class="flex justify-between items-center mb-2">
                                    <div class="font-bold">
                                        {{ treatment.name }}
                                    </div>
                                    <div class="font-bold text-[var(--primary-color)] text-base">
                                        S/ {{ Number(treatment.cost).toLocaleString('es-PE', { minimumFractionDigits: 2 }) }}
                                    </div>
                                </div>
                                <div v-if="treatment.description" class="mb-2">
                                    {{ treatment.description }}
                                </div>
                                <div class="flex gap-2">
                                    <button @click="openTreatmentModal(specialty.id, treatment.id)"
                                        class="bg-[var(--primary-color)] hover:bg-[#07294d] rounded-xl p-2 shadow-md transition-all">
                                        <iconEdit class="w-4 h-4 icon-white" :fontControlled="false" />
                                    </button>
                                    <button @click="deleteTreatment(specialty.id, treatment.id)"
                                        class="bg-[var(--text-primary)] hover:bg-gray-800 rounded-xl p-2 shadow-md transition-all">
                                        <iconDelete class="w-4 h-4 icon-white" :fontControlled="false" />
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Specialty Modal -->
        <div v-if="specialtyModal"
            class="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center z-50 p-4">
            <div class="bg-white rounded-3xl p-8 max-w-md w-full shadow-3xl">
                <div class="flex justify-between items-center mb-6 pb-4 border-b-2 border-gray-100">
                    <h2 class="text-2xl font-bold text-gray-800">
                        {{ editingSpecialty ? 'Editar Especialidad' : 'Nueva Especialidad' }}
                    </h2>
                    <button @click="closeSpecialtyModal"
                        class="text-2xl text-gray-400 hover:text-gray-600 transition-colors">
                        ×
                    </button>
                </div>

                <form @submit.prevent="handleSpecialtySubmit">
                    <div class="mb-5">
                        <label class="block mb-2 font-semibold text-gray-800">
                            Nombre de la especialidad
                        </label>
                        <input v-model="specialtyForm.name" type="text"
                            class="w-full px-4 py-3 border-2 border-gray-200 rounded-xl text-base outline-none transition-colors focus:border-indigo-500"
                            required />
                    </div>

                    <div class="flex gap-4 justify-end">
                        <button type="button" @click="closeSpecialtyModal"
                            class="px-6 py-3 bg-gray-500 text-white rounded-full font-semibold transition-all duration-300 hover:bg-gray-600">
                            Cancelar
                        </button>
                        <button type="submit"
                            class="px-6 py-3 bg-indigo-500 text-white rounded-full font-semibold transition-all duration-300 hover:bg-indigo-600">
                            {{ editingSpecialty ? 'Actualizar' : 'Guardar' }}
                        </button>
                    </div>
                </form>
            </div>
        </div>

        <!-- Treatment Modal -->
        <div v-if="treatmentModal"
            class="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center z-50 p-4">
            <div class="bg-white rounded-3xl p-8 max-w-md w-full shadow-3xl">
                <div class="flex justify-between items-center mb-6 pb-4 border-b-2 border-gray-100">
                    <h2 class="text-2xl font-bold text-gray-800">
                        {{ editingTreatment ? 'Editar Tratamiento' : 'Nuevo Tratamiento' }}
                    </h2>
                    <button @click="closeTreatmentModal"
                        class="text-2xl text-gray-400 hover:text-gray-600 transition-colors">
                        ×
                    </button>
                </div>

                <form @submit.prevent="handleTreatmentSubmit">
                    <div class="mb-5">
                        <label class="block mb-2 font-semibold text-gray-800">
                            Nombre del tratamiento
                        </label>
                        <input v-model="treatmentForm.name" type="text"
                            class="w-full px-4 py-3 border-2 border-gray-200 rounded-xl text-base outline-none transition-colors focus:border-indigo-500"
                            required />
                    </div>

                    <div class="mb-5">
                        <label class="block mb-2 font-semibold text-gray-800">
                            Costo (S/)
                        </label>
                        <input v-model="treatmentForm.cost" type="number" step="0.01"
                            class="w-full px-4 py-3 border-2 border-gray-200 rounded-xl text-base outline-none transition-colors focus:border-indigo-500"
                            required />
                    </div>

                    <div class="flex gap-4 justify-end">
                        <button type="button" @click="closeTreatmentModal"
                            class="px-6 py-3 bg-gray-500 text-white rounded-full font-semibold transition-all duration-300 hover:bg-gray-600">
                            Cancelar
                        </button>
                        <button type="submit"
                            class="px-6 py-3 bg-indigo-500 text-white rounded-full font-semibold transition-all duration-300 hover:bg-indigo-600">
                            {{ editingTreatment ? 'Actualizar' : 'Guardar' }}
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import IconAdd from '~/assets/icons/add.svg';
import iconSearch from '~/assets/icons/search.svg';
import iconEdit from '~/assets/icons/edit-pen.svg';
import iconDelete from '~/assets/icons/delete.svg';
import { onMounted } from 'vue'
import { useFetch } from '#app'


const searchTerm = ref('')
const filter = ref('all')
const specialtyModal = ref(false)
const treatmentModal = ref(false)
const editingSpecialty = ref(null)
const editingTreatment = ref(null)
const currentSpecialtyId = ref(null)
const nextSpecialtyId = ref(5)
const nextTreatmentId = ref(7)
const specialties = ref([])

// Form states
const specialtyForm = ref({ name: '', description: '' })
const treatmentForm = ref({ name: '', cost: '', description: '' })


onMounted(() => {
  cargarAreas()
})

// Computed properties
const filteredSpecialties = computed(() => {
  return specialties.value.filter(specialty => {
    const name = specialty.name ?? ''
    const description = specialty.description ?? ''
    const treatments = specialty.treatments ?? []

    const matchesSearch =
      name.toLowerCase().includes(searchTerm.value.toLowerCase()) ||
      description.toLowerCase().includes(searchTerm.value.toLowerCase()) ||
      treatments.some(treatment =>
        (treatment.name ?? '').toLowerCase().includes(searchTerm.value.toLowerCase())
      )

    const matchesFilter =
      filter.value === 'all' ||
      (filter.value === 'with-treatments' && treatments.length > 0) ||
      (filter.value === 'without-treatments' && treatments.length === 0)

    return matchesSearch && matchesFilter
  })
})

// Methods
const openSpecialtyModal = (specialtyId = null) => {
    editingSpecialty.value = specialtyId
    if (specialtyId) {
        const specialty = specialties.value.find(s => s.id === specialtyId)
        specialtyForm.value = { name: specialty.name, description: specialty.description }
    } else {
        specialtyForm.value = { name: '', description: '' }
    }
    specialtyModal.value = true
}

const closeSpecialtyModal = () => {
    specialtyModal.value = false
    editingSpecialty.value = null
    specialtyForm.value = { name: '', description: '' }
}

const openTreatmentModal = (specialtyId, treatmentId = null) => {
    currentSpecialtyId.value = specialtyId
    editingTreatment.value = treatmentId
    if (treatmentId) {
        const specialty = specialties.value.find(s => s.id === specialtyId)
        const treatment = specialty.treatments.find(t => t.id === treatmentId)
        treatmentForm.value = {
            name: treatment.name,
            cost: treatment.cost.toString(),
            description: treatment.description || ''
        }
    } else {
        treatmentForm.value = { name: '', cost: '', description: '' }
    }
    treatmentModal.value = true
}

const closeTreatmentModal = () => {
    treatmentModal.value = false
    editingTreatment.value = null
    currentSpecialtyId.value = null
    treatmentForm.value = { name: '', cost: '', description: '' }
}

const handleSpecialtySubmit = async () => {
  const token = localStorage.getItem('token')
  const payload = {
  nombre: specialtyForm.value.name,
  descripcion: specialtyForm.value.description
}


  try {
    if (editingSpecialty.value) {
      // Actualizar área existente
      await fetch(`http://localhost:8080/api/areas/${editingSpecialty.value}`, {
        method: 'PUT',
        headers: {
          Authorization: `Bearer ${token}`,
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(payload)
      })
    } else {
      // Crear nueva área
      await fetch('http://localhost:8080/api/areas', {
        method: 'POST',
        headers: {
          Authorization: `Bearer ${token}`,
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(payload)
      })
    }

    await cargarAreas() //Recargar lista desde backend
    closeSpecialtyModal()
  } catch (error) {
    console.error('Error al guardar área:', error)
  }
}



const handleTreatmentSubmit = async () => {
  const token = localStorage.getItem('token')
  if (!token) {
  alert('No hay token válido. Inicia sesión nuevamente.');
  return;
}

  const cost = parseFloat(treatmentForm.value.cost)

  if (!treatmentForm.value.name || cost <= 0 || isNaN(cost)) {
  alert('El nombre y un precio válido son obligatorios.')
  return
}

  const payload = {
  nombre: treatmentForm.value.name,
  precio: cost,
   areaId: currentSpecialtyId.value
}

  try {
    const url = editingTreatment.value
      ? `http://localhost:8080/api/tratamientos/${editingTreatment.value}`
      : `http://localhost:8080/api/tratamientos`

    const method = editingTreatment.value ? 'PUT' : 'POST'

    await fetch(url, {
      method,
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(payload)
    })

    await cargarAreas()
    closeTreatmentModal()
  } catch (error) {
    console.error('Error al guardar tratamiento:', error)
  }
}




const cargarAreas = async () => { 
  try {
    const token = localStorage.getItem('token')
    const res = await fetch('http://localhost:8080/api/areas', {
      method: 'GET',
      headers: {
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    })

    if (!res.ok) throw new Error('Error al cargar áreas')
    const data = await res.json()

    console.log('JSON crudo recibido:', data)

    specialties.value = data.map(area => ({
      id: area.id,
      name: area.nombre ?? 'Sin nombre',
      description: area.descripcion ?? '',
      treatments: (area.tratamientos ?? []).map(t => ({
        id: t.id,
        name: t.nombre ?? 'Sin nombre',
        cost: t.precio ?? 0,
        description: t.descripcion ?? ''
      }))
    }))

    nextSpecialtyId.value = Math.max(...specialties.value.map(s => s.id), 0) + 1
    nextTreatmentId.value = Math.max(
      ...specialties.value.flatMap(s => s.treatments.map(t => t.id)),
      0
    ) + 1

  } catch (err) {
    console.error('Error al cargar áreas:', err)
  }
}





const deleteSpecialty = async (id) => {
  const specialty = specialties.value.find(s => s.id === id)

  if ((specialty.treatments ?? []).length > 0) {
    alert('Esta especialidad tiene tratamientos asignados. Elimínalos primero.')
    return
  }

  const confirmed = confirm('¿Seguro que deseas eliminar esta especialidad?')
  if (!confirmed) return

  const token = localStorage.getItem('token')

  try {
    const res = await fetch(`http://localhost:8080/api/areas/${id}`, {
      method: 'DELETE',
      headers: { Authorization: `Bearer ${token}` }
    })

    if (!res.ok) throw new Error('No se pudo eliminar la especialidad')

    await cargarAreas()
  } catch (err) {
    console.error('Error al eliminar especialidad:', err)
  }
}



const deleteTreatment = async (specialtyId, treatmentId) => {
  const confirmed = confirm('¿Estás seguro de que deseas eliminar este tratamiento?')
  if (!confirmed) return

  const token = localStorage.getItem('token')

  try {
    const res = await fetch(`http://localhost:8080/api/tratamientos/${treatmentId}`, {
      method: 'DELETE',
      headers: { Authorization: `Bearer ${token}` }
    })

    if (!res.ok) throw new Error('No se pudo eliminar el tratamiento')

    await cargarAreas() // Recargás desde backend
  } catch (err) {
    console.error('Error al eliminar tratamiento:', err)
  }
}


// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Gestión de Especialidades | ' + APP_NAME;
const pageUrl = `${baseUrl}/especialidades`;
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