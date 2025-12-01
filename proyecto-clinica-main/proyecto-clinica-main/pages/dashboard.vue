<template>  
  <div class="px-6 py-3">
    <!-- Título del dashboard -->
    <h1 class="text-md font-bold mb-4">Dashboard Administrador</h1>

    <!-- Tarjetas de métricas -->
    <div class="flex flex-wrap justify-center gap-6 mb-4">
      <!-- Total de pacientes -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Total Pacientes</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.totalPacientes }}</p>
      </div>

      <!-- Citas del día -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Citas del día</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.citasHoy }}</p>
      </div>

      <!-- Citas del mes -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Citas del mes</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.citasMes }}</p>
      </div>

      <!-- Total de odontólogos -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Total Odontólogos</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.totalOdontologos }}</p>
      </div>

      <!-- Cantidad de asistentes -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Asistentes</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.totalAsistentes }}</p>
      </div>

      <!-- Tratamientos registrados -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Tratamientos</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.totalTratamientos }}</p>
      </div>

      <!-- Cantidad de especialidades -->
      <div class="bg-[var(--accent-color2)] shadow-lg rounded-xl p-4 text-center flex-1 min-w-[200px] max-w-[250px]">
        <p class="font-bold text-md mb-2">Especialidades</p>
        <p class="text-2xl font-bold text-[var(--primary-color)]">{{ resumen.totalEspecialidades }}</p>
      </div>
    </div>

    <!-- Reportes con acordeón -->
<details class="mb-6">
  <summary class="cursor-pointer font-bold text-md bg-white px-4 py-2 rounded shadow border border-[var(--primary-color)]">
    Reportes
  </summary>

  <div class="grid md:grid-cols-2 gap-4 mt-4">

    <!-- Citas por fecha -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Citas por fecha</p>
      <p class="text-sm text-gray-600 mb-1">Hoy: 12 citas</p>
      <p class="text-sm text-gray-600 mb-1">Esta semana: 54 citas</p>
      <p class="text-sm text-gray-600">Este mes: 200 citas</p>
      <div class="flex gap-2 mt-3">
        <button class="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600 text-sm">PDF</button>
        <button class="bg-green-500 text-white px-3 py-1 rounded hover:bg-green-600 text-sm">Excel</button>
      </div>
    </div>

    <!-- Tratamientos más frecuentes -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Tratamientos más frecuentes</p>
      <ul class="text-sm text-gray-600 list-disc list-inside">
        <li>Limpieza dental (30)</li>
        <li>Extracción (22)</li>
        <li>Resina (18)</li>
      </ul>
      <div class="flex gap-2 mt-3">
        <button class="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600 text-sm">PDF</button>
        <button class="bg-green-500 text-white px-3 py-1 rounded hover:bg-green-600 text-sm">Excel</button>
      </div>
    </div>

    <!-- Citas por odontólogo -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Citas por odontólogo</p>
      <ul class="text-sm text-gray-600 list-disc list-inside">
        <li>Dra. Ramos: 25 citas</li>
        <li>Dr. Pérez: 18 citas</li>
        <li>Dr. Díaz: 11 citas</li>
      </ul>
    </div>

    <!-- Pacientes frecuentes -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Pacientes frecuentes</p>
      <ul class="text-sm text-gray-600 list-disc list-inside">
        <li>Juan Pérez (5 citas)</li>
        <li>María López (4 citas)</li>
        <li>Carlos Díaz (4 citas)</li>
      </ul>
      <div class="flex gap-2 mt-3">
        <button class="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600 text-sm">PDF</button>
        <button class="bg-green-500 text-white px-3 py-1 rounded hover:bg-green-600 text-sm">Excel</button>
      </div>
    </div>

    <!-- Pacientes inactivos -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Pacientes inactivos</p>
      <ul class="text-sm text-gray-600 list-disc list-inside">
        <li>Andrea Torres</li>
        <li>Luis Fernández</li>
        <li>Laura Castañeda</li>
      </ul>
      <div class="flex gap-2 mt-3">
        <button class="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600 text-sm">PDF</button>
        <button class="bg-green-500 text-white px-3 py-1 rounded hover:bg-green-600 text-sm">Excel</button>
      </div>
    </div>

    <!-- Tratamientos por odontólogo -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Tratamientos por odontólogo</p>
      <p class="text-sm text-gray-600">Ejemplo: Dra. Ramos realizó 12 limpiezas</p>
    </div>

    <!-- Horarios con más demanda -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Horarios con más demanda</p>
      <p class="text-sm text-gray-600">10:00 AM - 12:00 PM (35 citas)</p>
    </div>

    <!-- Comparativa de citas -->
    <div class="bg-white shadow-md rounded-lg p-4 border border-[var(--primary-color)]">
      <p class="font-semibold mb-2">Comparativa de citas</p>
      <p class="text-sm text-gray-600">Junio: 180 citas | Julio: 200 citas</p>
      <div class="flex gap-2 mt-3">
        <button class="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600 text-sm">PDF</button>
        <button class="bg-green-500 text-white px-3 py-1 rounded hover:bg-green-600 text-sm">Excel</button>
      </div>
    </div>

  </div>
</details>

    <!-- Acciones rápidas -->
    <h1 class="text-md font-bold mb-4">Acciones rápidas</h1>
    <div class="relative overflow-hidden">
      <!-- Botón Izquierdo -->
      <button v-if="mostrarBotonIzquierdo" @click="scrollLeft"
        class="absolute left-0 top-1/2 -translate-y-1/2 bg-white rounded-full p-1 shadow-md z-10">
        <IconChevronRight class="w-7 h-7 icon-blue rotate-180" :fontControlled="false" />
      </button>

      <div ref="slider" class="flex gap-5 overflow-x-auto mb-4 snap-x scroll-smooth scrollbar-hidden" @scroll="verificarScroll">
        <NuxtLink to="/citas-form">
          <div class="bg-[var(--card-color)] shadow-lg rounded-lg w-[280px] h-[140px] flex flex-col items-center justify-center snap-start shrink-0">
            <IconAddAppointment class="w-[70px] h-[70px] icon-blue mb-2" :fontControlled="false" />
            <p class="text-center font-bold font-base text-[var(--primary-color)]">NUEVA CITA</p>
          </div>
        </NuxtLink>

        <NuxtLink to="/pacientes-form">
          <div class="bg-[var(--card-color2)] shadow-lg rounded-lg w-[280px] h-[140px] flex flex-col items-center justify-center snap-start shrink-0">
            <IconAddClient class="w-[70px] h-[70px] icon-blue mb-2" :fontControlled="false" />
            <p class="text-center font-bold font-base text-[var(--primary-color)]">REGISTRAR PACIENTE</p>
          </div>
        </NuxtLink>

        <NuxtLink to="/agenda">
          <div class="bg-[var(--card-color)] shadow-lg rounded-lg w-[280px] h-[140px] flex flex-col items-center justify-center snap-start shrink-0">
            <IconAgenda class="w-[70px] h-[70px] icon-blue mb-2" :fontControlled="false" />
            <p class="text-center font-bold font-base text-[var(--primary-color)]">AGENDA GLOBAL</p>
          </div>
        </NuxtLink>

        <NuxtLink to="/pacientes">
          <div class="bg-[var(--card-color2)] shadow-lg rounded-lg w-[280px] h-[140px] flex flex-col items-center justify-center snap-start shrink-0">
            <IconClients class="w-[70px] h-[70px] icon-blue mb-2" :fontControlled="false" />
            <p class="text-center font-bold font-base text-[var(--primary-color)]">LISTA DE PACIENTES</p>
          </div>
        </NuxtLink>

        <NuxtLink to="/procedimientos">
          <div class="bg-[var(--card-color)] shadow-lg rounded-lg w-[280px] h-[140px] flex flex-col items-center justify-center snap-start shrink-0">
            <IconProcedure class="w-[70px] h-[70px] icon-blue mb-2" :fontControlled="false" />
            <p class="text-center font-bold font-base text-[var(--primary-color)]">PROCEDIMIENTOS</p>
          </div>
        </NuxtLink>
      </div>

      <!-- Botón Derecho -->
      <button v-if="mostrarBotonDerecho" @click="scrollRight"
        class="absolute right-0 top-1/2 -translate-y-1/2 bg-white rounded-full p-1 shadow-md z-10">
        <IconChevronRight class="w-7 h-7 icon-blue" :fontControlled="false" />
      </button>
    </div>
  </div>
</template>


<script setup>
import { ref, computed, onMounted } from 'vue';
import IconAddAppointment from '~/assets/icons/add-task.svg';
import IconAddClient from '~/assets/icons/user-add.svg';
import IconAgenda from '~/assets/icons/calendar.svg';
import IconProcedure from '~/assets/icons/procedure.svg';
import IconClients from '~/assets/icons/user.svg';
import IconChevronRight from '~/assets/icons/arrow-right.svg';


const resumen = ref({
  totalPacientes: 0,
  citasHoy: 0,
  citasMes: 0,
  totalOdontologos: 0,
  totalAsistentes: 0,
  totalTratamientos: 0,
  totalEspecialidades: 0
});



const cargarResumen = async () => {
  try {
    const token = localStorage.getItem('token');
    const res = await fetch('http://localhost:8080/api/dashboard/resumen', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    });

    if (!res.ok) throw new Error('Error al obtener resumen del dashboard');
    resumen.value = await res.json();
  } catch (error) {
    console.error('Error cargando dashboard:', error);
    alert('No se pudo cargar el resumen del dashboard');
  }
};



onMounted(() => {
  cargarResumen();
});



const mostrarTodas = ref(false);


const slider = ref(null);
const mostrarBotonIzquierdo = ref(false);
const mostrarBotonDerecho = ref(true);

function verificarScroll() {
    const el = slider.value;
    if (!el) return;

    // Mostrar el botón izquierdo si hay scroll hacia atrás disponible
    mostrarBotonIzquierdo.value = el.scrollLeft > 0;
    const maxScrollLeft = el.scrollWidth - el.clientWidth;
    mostrarBotonDerecho.value = el.scrollLeft < maxScrollLeft - 5;
}

function scrollRight() {
    const el = slider.value;
    if (!el) return;

    const scrollAmount = el.querySelector('div')?.offsetWidth + 20 || 300;
    el.scrollBy({ left: scrollAmount, behavior: 'smooth' });
}

function scrollLeft() {
    const el = slider.value;
    if (!el) return;

    const scrollAmount = el.querySelector('div')?.offsetWidth + 20 || 300;
    el.scrollBy({ left: -scrollAmount, behavior: 'smooth' });
}

// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Dashboard | ' + APP_NAME;
const pageUrl = `${baseUrl}/dashboard`;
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