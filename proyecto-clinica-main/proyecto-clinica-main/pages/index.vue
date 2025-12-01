<template>
    <div class="min-h-screen flex flex-col items-center justify-center p-4"
        style="background: linear-gradient(to bottom, rgba(134, 167, 252, 0) 0%, #0174BE 50%, #0C356A 100%);">
        <!-- Logo arriba del formulario -->
        <img src="/images/logo-main.png" alt="Logo" class="h-[80px] mb-4" />

        <!-- Contenedor del login -->
        <div class="bg-white/90 p-6 rounded-2xl shadow-lg w-full max-w-md text-center">
            <h2 class="text-2xl font-bold mb-2">Bienvenido</h2>
            <p class="mb-4 font-medium text-sm">Por favor inicia sesión para ingresar al sistema</p>

            <form @submit.prevent="handleLogin" class="text-left ">
                <label class="block mb-1 font-bold text-sm">Usuario</label>
                <input v-model="username" type="text"
                    class="w-full px-3 py-2 border-2 border-[var(--primary-color)] text-sm rounded-lg mb-4 focus:outline-none focus:ring-1 focus:ring-[var(--primary-color)]" />

                <label class="block mb-1 font-bold text-sm">Contraseña</label>
                <input v-model="password" type="password"
                    class="w-full px-3 py-2 border-2 border-[var(--primary-color)] text-sm rounded-lg mb-6 focus:outline-none focus:ring-1 focus:ring-[var(--primary-color)]" />

                <div class="flex justify-center">
                    <button type="submit"
                        class="sm:max-w-xs w-full bg-[var(--primary-color)] hover:bg-[#07294d] text-white text-base font-bold py-2 rounded-lg shadow-md transition duration-300">
                        Iniciar Sesión
                    </button>
                </div>
            </form>
        </div>
    </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useUserStore } from '@/store/user';

const username = ref('');
const password = ref('');
const router = useRouter();
const userStore = useUserStore();
 


const handleLogin = async () => {
  try {
    const response = await fetch('http://localhost:8080/api/usuarios/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        usuario: username.value.trim(),
        contrasena: password.value.trim()
      }),
    })

    if (!response.ok) {
      alert('Credenciales incorrectas')
      return
    }

    const data = await response.json()
    console.log('Usuario autenticado:', data)

    const usuario = data.usuario
    const token = data.token

    if (!usuario || !usuario.rolNombre) {
      alert('No se pudo determinar el rol del usuario')
      return
    }

    const rolSinTildes = usuario.rolNombre.normalize('NFD').replace(/[\u0300-\u036f]/g, '').toUpperCase()
    console.log('Rol sin tildes:', rolSinTildes)

    // Guardar token y usuario
    localStorage.setItem('token', token)
    localStorage.setItem('usuario', JSON.stringify(usuario))

    // Actualizar Pinia store
    userStore.setUser({
      ...usuario,
      rol: rolSinTildes
    })

    const rutasPorRol = {
      ADMINISTRADOR: '/dashboard',
      ASISTENTE: '/citas',
      ODONTOLOGO: '/agenda'
    }

    const rutaDestino = rutasPorRol[rolSinTildes] || '/'
    router.push(rutaDestino)

    username.value = ''
    password.value = ''

  } catch (err) {
    console.error('Error en login:', err)
    alert('Error al iniciar sesión')
  }
}




// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Login | ' + APP_NAME;
const pageUrl = `${baseUrl}/`;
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