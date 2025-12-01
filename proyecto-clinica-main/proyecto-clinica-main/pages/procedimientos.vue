<template>
    <div class="px-6 py-4 mx-auto text-sm">
        <!-- Título -->
        <h1 class="text-xl font-bold text-center mb-4 text-[var(--primary-color)]">PROCEDIMIENTOS</h1>

        <!-- Búsqueda -->
        <div
            class="w-full flex items-center px-3 py-2 border border-[var(--primary-color)] rounded-lg bg-white shadow-md mb-4">
            <input v-model="busqueda" type="text" placeholder="Buscar procedimientos..." class="flex-1 outline-none text-sm" />
            <iconSearch class="w-5 h-5 icon-blue" :fontControlled="false" />
        </div>

        <!-- Categorías -->
        <div class="flex flex-wrap justify-center gap-4 mb-4">
            <button v-for="cat in categorias" :key="cat.value" @click="seleccionarCategoria(cat.value)" :class="['px-4 py-2 rounded-lg font-bold transition',
                categoria === cat.value ? 'bg-[var(--secondary-color)] text-white border-[var(--secondary-color)]' : 'border-gray-200 bg-white',
                'border backdrop-blur-md hover:shadow-md']">
                {{ cat.label }}
            </button>
        </div>

        <!-- Resultados -->
        <div v-if="procedimientosFiltrados.length" class="grid gap-6 grid-cols-1 sm:grid-cols-2 lg:grid-cols-3">
            <div v-for="(proc, index) in procedimientosFiltrados" :key="index"
                class="bg-white backdrop-blur p-4 rounded-lg shadow-md hover:-translate-y-1 hover:shadow-lg transition">
                <h3 class="text-lg font-bold">{{ proc.name }}</h3>
                <p class="text-[var(--primary-color)] font-bold text-base mb-1">{{ proc.cost }}</p>
                <span class="inline-block bg-[var(--card-color)] text-[var(--primary-color)] text-xs font-semibold px-3 py-1 rounded-full">{{
                    getNombreCategoria(proc.category) }}</span>
            </div>
        </div>

        <p v-else class="text-center text-lg mt-10 font-bold">
            No se encontraron procedimientos que coincidan con tu búsqueda
        </p>
    </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import iconSearch from '~/assets/icons/search.svg';

const busqueda = ref('')
const categoria = ref('all')

const procedimientos = [
    { name: "Brackets Metálicos", cost: "S/ 1,200", category: "ortodoncia" },
    { name: "Brackets Cerámicos", cost: "S/ 1,800", category: "ortodoncia" },
    { name: "Invisalign", cost: "S/ 8,500", category: "ortodoncia" },
    { name: "Retenedores", cost: "S/ 350", category: "ortodoncia" },
    { name: "Extracción Simple", cost: "S/ 80", category: "cirugia" },
    { name: "Cirugía de Cordales", cost: "S/ 300", category: "cirugia" },
    { name: "Endodoncia Unirradicular", cost: "S/ 250", category: "endodoncia" },
    { name: "Limpieza Dental", cost: "S/ 80", category: "periodoncia" },
    { name: "Corona de Porcelana", cost: "S/ 600", category: "protesis" },
    { name: "Blanqueamiento Dental", cost: "S/ 350", category: "estetica" },
    { name: "Consulta Odontológica", cost: "S/ 50", category: "prevencion" },
    // Agrega más si deseas
]

const categorias = [
    { label: 'Todos', value: 'all' },
    { label: 'Ortodoncia', value: 'ortodoncia' },
    { label: 'Cirugía Oral', value: 'cirugia' },
    { label: 'Endodoncia', value: 'endodoncia' },
    { label: 'Periodoncia', value: 'periodoncia' },
    { label: 'Prótesis', value: 'protesis' },
    { label: 'Estética Dental', value: 'estetica' },
    { label: 'Prevención', value: 'prevencion' }
]

const seleccionarCategoria = (value) => {
    categoria.value = value
}

const getNombreCategoria = (cat) => {
    const match = categorias.find(c => c.value === cat)
    return match ? match.label : cat
}

const procedimientosFiltrados = computed(() => {
    return procedimientos.filter(p => {
        const coincideCategoria = categoria.value === 'all' || p.category === categoria.value
        const coincideBusqueda = p.name.toLowerCase().includes(busqueda.value.toLowerCase())
        return coincideCategoria && coincideBusqueda
    })
})

// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Procedimientos | ' + APP_NAME;
const pageUrl = `${baseUrl}/procedimientos`;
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