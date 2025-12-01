<template>
  <div class="px-6 pb-4 mx-auto">
    <!-- Volver -->
    <div class="flex items-center text-[var(--secondary-color)] cursor-pointer mb-4"
      @click="$router.push('/usuarios')">
      <IconArrowLeft class="w-5 h-5 mr-1" :fontControlled="false" />
      <span class=" text-sm font-bold">Volver a Usuarios</span>
    </div>

    <!-- Título -->
    <h1 class="text-xl font-bold mb-4 text-[var(--primary-color)] uppercase">
      {{ esEdicion ? 'Editar Usuario' : 'Agregar Usuario' }}
    </h1>

    <!-- Nombres, apellidos y telefono -->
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
        <label class="block font-bold mb-1 text-sm">Teléfono:</label>
        <input type="tel"
        v-model="telefono"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="999999999" maxlength="9" minlength="9" required />
      </div>
      
    </div>

    <!-- Username password rol -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
      <div>
        <label class="block font-bold mb-1 text-sm">Nombre de usuario:</label>
        <input type="text"
        v-model="usuario"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          placeholder="username" required />
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Contraseña:</label>
        <input
          type="password"
          v-model="contrasena"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"
          :required="!esEdicion"
          placeholder="Dejar en blanco para mantener la contraseña actual"/>
      </div>
      <div>
        <label class="block font-bold mb-1 text-sm">Rol:</label>
        <select v-model="rolSeleccionado"
          class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm text-center outline-none focus:ring-1 focus:ring-[var(--primary-color)]">
          <option disabled value="">-Seleccionar rol-</option>
          <option v-for="rol in roles" :key="rol.id" :value="rol">
            {{ rol.tipo }}
          </option>
        </select>
      </div>
    </div>

    <!-- Botón Registrar/Guardar -->
    <div class="flex justify-center">
      <button @click="esEdicion ? guardarUsuario() : registrarUsuario()"
        class="bg-[var(--text-primary)] text-[var(--background-color)] font-bold px-10 py-2 rounded-lg max-w-xs text-sm shadow-md hover:bg-gray-800">
        {{ esEdicion ? 'GUARDAR' : 'REGISTRAR' }}
      </button>
    </div>

    <!-- Modal Confirmación -->
    <WidgetsModal v-if="isModalVisible" :showCloseButton="false" :isVisible="isModalVisible" @close="closeModal"
      :paddingContent="true" maxWidth="max-w-md">
      <div class="text-md font-bold my-6">Paciente creado correctamente</div>
    </WidgetsModal>

    <!-- Modal Error -->
  </div>
</template>

<script setup>
import { useRouter, useRoute } from 'vue-router'
import { ref, onMounted } from 'vue'
import IconArrowLeft from '~/assets/icons/arrow-left-circle.svg'

// Router
const router = useRouter()
const isModalVisible = ref(false)
const roles = ref([])
const rolSeleccionado = ref('')
const route = useRoute()

// leer el id desde la URL
const usuarioId = ref(route.query.id)



const validarUsuarioForm = () => {
  const errores = [];

  if (!nombres.value) errores.push('⚠️ Nombres obligatorios');
  if (!apellidos.value) errores.push('⚠️ Apellidos obligatorios');

  if (!telefono.value || telefono.value.length !== 9 || isNaN(Number(telefono.value))) {
    errores.push('⚠️ Teléfono debe tener 9 dígitos numéricos');
  }

  if (!usuario.value) errores.push('⚠️ Usuario obligatorio');

  // Solo exigir contraseña si estamos creando (no en edición)
  if (!esEdicion.value && !contrasena.value) {
    errores.push('⚠️ Contraseña obligatoria');
  }

  if (!rolSeleccionado.value || !rolSeleccionado.value.id) {
    errores.push('⚠️ Selecciona un rol válido');
  }

  return errores;
}



// Cargar roles al montar el componente
onMounted(async () => {
  try {
    // Obtener token desde localStorage
    const token = localStorage.getItem('token')

    // Cargar roles con token
    const resRoles = await fetch('http://localhost:8080/api/roles', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })

    if (!resRoles.ok) {
      throw new Error(`Error HTTP: ${resRoles.status}`)
    }

    const todosLosRoles = await resRoles.json()

    //Filtra solo los roles permitidos para asignar (ODONTÓLOGO y ASISTENTE)
    roles.value = todosLosRoles.filter(r => {
    const tipo = r.tipo.normalize('NFD').replace(/[\u0300-\u036f]/g, '').trim().toUpperCase()
    return tipo === 'ODONTOLOGO' || tipo === 'ASISTENTE'
    })

    // Si hay ID en la URL, cargar usuario
    if (usuarioId.value) {
      esEdicion.value = true

      const resUsuario = await fetch(`http://localhost:8080/api/usuarios/${usuarioId.value}`, {
        headers: {
          'Authorization': `Bearer ${token}`
        }
      })

      if (!resUsuario.ok) throw new Error('Usuario no encontrado')
      const data = await resUsuario.json()

      nombres.value = data.nombres
      apellidos.value = data.apellidos
      usuario.value = data.usuario
      telefono.value = data.telefono
      contrasena.value = ''
      rolSeleccionado.value = roles.value.find(r => r.id === data.rolId) || ''
    }

  } catch (error) {
    console.error('Error al cargar datos:', error)
  }
})


// definimos los campos del formulario
const nombres = ref('')
const apellidos = ref('')
const usuario = ref('')
const contrasena = ref('')
const telefono = ref('')
const rol = ref('')


// Modales
const closeModal = () => {
  isModalVisible.value = false
}

// Estado para edición (simulación)
const esEdicion = ref(false)



const guardarUsuario = () => {
  registrarUsuario(); 
}



const registrarUsuario = async () => {
  const errores = validarUsuarioForm();
  if (errores.length > 0) {
    alert('Revisa los siguientes campos:\n\n' + errores.join('\n'));
    return;
  }

  const url = usuarioId.value
    ? `http://localhost:8080/api/usuarios/${usuarioId.value}`
    : 'http://localhost:8080/api/usuarios';

  const metodo = usuarioId.value ? 'PUT' : 'POST';

  try {
    const token = localStorage.getItem('token');
    if (!token) {
      alert('No hay token válido. Por favor, inicia sesión.');
      return;
    }

    const userPayload = {
      nombres: nombres.value,
      apellidos: apellidos.value,
      usuario: usuario.value,
      telefono: telefono.value,
      rolId: rolSeleccionado.value.id,
    };

    if (!usuarioId.value || contrasena.value) {
      userPayload.contrasena = contrasena.value;
    }

    const response = await fetch(url, {
      method: metodo,
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`,
      },
      body: JSON.stringify(userPayload),
    });

    if (!response.ok) throw new Error('Error al guardar usuario');

    isModalVisible.value = true;
    router.push("/usuarios");

  } catch (error) {
    alert('Error al guardar usuario');
    console.error(error);
  }
};


// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Formulario de usuarios | ' + APP_NAME;
const pageUrl = `${baseUrl}/usuarios-form`;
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