<template>
    <div>
        <header class="flex items-center justify-between px-4 py-3 fixed top-0 left-0 right-0 z-40 bg-color">

            <!-- Icono Menú -->
            <button @click="toggleMenu" class="h-8 w-8 flex items-center justify-center" aria-label="Abrir menú">
                <img :src="isMenuOpen ? '/images/icons/close.svg' : '/images/icons/menu.svg'" alt="Menú"
                    class="cont-menu" />
            </button>

            <!-- Logo centrado -->
            <div class="absolute left-1/2 transform -translate-x-1/2">
                <NuxtLink to="/" @click="closeMenu">
                    <img src="/images/logo-main.png" alt="Logo" class="h-14 cont-header-logo" />
                </NuxtLink>
            </div>

            <!-- Icono Usuario -->
            <div class="relative">
                <button @click="togglePerfil" class="h-8 flex items-center gap-2 px-3 py-1 rounded hover:bg-gray-100" aria-label="Perfil de usuario">
                    <IconUser class="cont-user icon-color" />
                    <span class="text-sm font-medium text-gray-700">
                    {{ user?.nombres || 'Usuario' }}
                    </span>
                </button>

                <!-- Menú desplegable solo con "Cerrar sesión" -->
                <div v-if="mostrarMenu" class="absolute right-0 mt-2 w-44 bg-white border rounded shadow-md z-50">
                    <button @click="cerrarSesion" class="w-full text-left px-4 py-2 text-sm text-red-600 hover:bg-red-100">
                    🔒 Cerrar sesión
                    </button>
                </div>
            </div>


        </header>

        <!-- Overlay oscuro cuando el menú o el carrito están abiertos -->
        <div v-if="isMenuOpen || isPerfilOpen" class="fixed inset-0 bg-black/40 z-30" @click="closeOverlays"></div>

        <!-- Sidebar izquierdo (Menú) -->
        <!-- Sidebar izquierdo (Menú) --> 
                <transition name="slide-left">
                <nav
                    v-if="isMenuOpen"
                    class="fixed left-0 w-full h-full sm:w-[25%] bg-color z-40 flex flex-col px-4"
                    style="top: 56px; height: calc(100vh - 56px);"
                >
                    <ul v-if="menus.length" class="flex flex-col flex-grow">
                    <li v-for="(item, index) in menus" :key="index">
                        <NuxtLink
                        :to="item.to"
                        @click.prevent="toggleMenu"
                        exact-active-class="text-selected"
                        class="flex items-center gap-3 text-sm px-3 py-2 transition-all duration-200 ease-in-out hover:translate-x-1"
                        >
                        <component
                            :is="item.icon"
                            class="w-6 h-6"
                            :fontControlled="false"
                            :class="{ 'icon-blue': route.path === item.to }"
                        />
                        {{ item.label }}
                        </NuxtLink>
                    </li>
                    </ul>
                </nav>
                </transition>

        <!-- Sidebar derecho (Perfil) -->
        <transition name="fade">
            <div v-if="isPerfilOpen" class="absolute top-[56px] mt-2 bg-color rounded-lg shadow-lg z-40 p-4 flex flex-col gap-3 text-sm
           w-60 max-w-[90vw] sm:w-60 sm:right-2 right-1">
                <div class="flex items-center gap-2 justify-center">
                    <IconUser class="w-8 h-8" :fontControlled="false" />
                    <span class="font-semibold">
                        {{ user ? user.nombres + ' ' + user.apellidos : 'Cargando...' }}
                        </span>
                </div>
                <button
                    class="flex items-center justify-center gap-2 text-primary font-bold transition-all duration-200 ease-in-out hover:translate-x-1"
                    @click="cerrarSesion">
                    Cerrar sesión
                    <IconLogout class="w-5 h-5 icon-blue" :fontControlled="false" />
                </button>

            </div>
        </transition>

    </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/store/user'
import { nextTick } from 'vue'
import IconUser from '~/assets/icons/user-circle.svg'
import IconDashboard from '~/assets/icons/dashboard.svg'
import IconAppointment from '~/assets/icons/appointment.svg'
import IconAgenda from '~/assets/icons/agenda.svg'
import IconPaciente from '~/assets/icons/user.svg'
import IconProcedure from '~/assets/icons/procedure.svg'
import IconReport from '~/assets/icons/report-bar.svg'
import IconClinic from '~/assets/icons/clinic-history.svg'
import IconLogout from '~/assets/icons/logout.svg'

const router = useRouter()
const route = useRoute()
const mostrarMenu = ref(false)
const isMenuOpen = ref(false)
const isPerfilOpen = ref(false)

const userStore = useUserStore()
const user = userStore.user

watchEffect(() => {
  console.log('📍 Ruta actual:', route.path)
})


// Restaurar usuario al refrescar si está en localStorage
onMounted(() => {
  const usuarioGuardado = localStorage.getItem('usuario')
  if (usuarioGuardado && !userStore.user) {
    userStore.setUser(JSON.parse(usuarioGuardado))
  }
  console.log('🧠 Menús para el rol:', rol.value, menus.value)

})

const rol = computed(() => userStore.user?.rol?.toUpperCase() || '')

const menus = computed(() => {
  switch (rol.value) {
    case 'ADMINISTRADOR':
      return [
        { label: 'Dashboard', icon: IconDashboard, to: '/dashboard' },
        { label: 'Agenda', icon: IconAgenda, to: '/agenda' },
        { label: 'Usuarios', icon: IconUser, to: '/usuarios' },
        { label: 'Pacientes', icon: IconPaciente, to: '/pacientes' },
        { label: 'Citas', icon: IconAppointment, to: '/citas' },
        { label: 'Especialidades', icon: IconProcedure, to: '/especialidades' },
        { label: 'Procedimientos', icon: IconProcedure, to: '/procedimientos' },
      ]
    case 'ASISTENTE':
      return [
        { label: 'Agenda', icon: IconAgenda, to: '/agenda' },
        { label: 'Pacientes', icon: IconPaciente, to: '/pacientes' },
        { label: 'Citas', icon: IconAppointment, to: '/citas' },
        { label: 'Procedimientos', icon: IconProcedure, to: '/procedimientos' },
      ]
    case 'ODONTOLOGO':
      return [
        { label: 'Agenda', icon: IconAgenda, to: '/agenda' },
        { label: 'Pacientes', icon: IconPaciente, to: '/pacientes' },
        { label: 'Procedimientos', icon: IconProcedure, to: '/procedimientos' },
      ]
    default:
      return []
  }
})


watchEffect(() => {
  console.log('🧭 Menú generado:', menus.value.map(m => m.to))
})


// Acciones para overlays y menú
const toggleMenu = () => {
  isMenuOpen.value = !isMenuOpen.value
}
const closeMenu = () => {
  isMenuOpen.value = false
}
const closeOverlays = () => {
  isMenuOpen.value = false
  isPerfilOpen.value = false
}
const togglePerfil = () => {
  mostrarMenu.value = !mostrarMenu.value
}
const closePerfil = () => {
  isPerfilOpen.value = false
}
const cerrarSesion = () => {
  userStore.logout()
  router.push('/')
}
</script>




<style scoped>
.cont-menu {
    width: 23px;
    height: 23px;
}

.cont-user {
    width: 25px;
    height: 25px;
}

.cont-header-logo {
    width: auto;
    height: 45px;
}

.slide-left-enter-active,
.slide-left-leave-active {
    transition: transform 0.3s ease-in-out;
}

.slide-left-enter-from,
.slide-left-leave-to {
    transform: translateX(-100%);
}

.fade-enter-active,
.fade-leave-active {
    transition: opacity 0.2s;
}

.fade-enter-from,
.fade-leave-to {
    opacity: 0;
}

@media (min-width: 1024px) {
    .cont-header-logo {
        width: auto;
        height: 55px;
    }

    .cont-menu {
        width: 25px;
        height: 25px;
    }

    .cont-user {
        width: 30px;
        height: 30px;
    }
}
</style>