<template>
  <div class="px-6 py-4 mx-auto text-sm">
    <!-- Perfil del paciente -->
    <div class="bg-white rounded-lg shadow-md p-4 mb-4">
      <div class="flex justify-between items-start">
        <div class="flex items-center">
          <div class="h-12 w-12 rounded-full bg-[var(--accent-color2)] flex items-center justify-center">
            <IconUser class="w-6 h-6 icon-blue" :fontControlled="false" />
          </div>
          <div class="ml-4">
            <h2 class="text-xl font-bold">{{ pacienteActual.nombres }} {{ pacienteActual.apellidos }}</h2>
            <div class="flex items-center mt-1">
              <span>{{ formatearFecha(pacienteActual.fechaNacimiento) }} ({{ edadActual }} años)</span>
            </div>
          </div>
        </div>
        <button
          class="bg-[var(--primary-color)] text-white px-4 py-2 rounded-lg flex items-center font-bold hover:bg-[#07294d]"
          @click="abrirFormularioNuevo">
          <Icon name="lucide:plus" size="16" class="mr-2" />
          Nuevo registro
        </button>
      </div>

      <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mt-4">
        <div class="space-y-3">
          <div class="flex items-center">
            <Icon name="lucide:phone" size="16" class="mr-3" />
            <span>{{ pacienteActual.telefono }}</span>
          </div>
          <div class="flex items-center">
            <Icon name="lucide:mail" size="16" class="mr-3" />
            <span>{{ pacienteActual.correo }}</span>
          </div>

          <div class="flex items-start">
            <Icon name="lucide:alert-triangle" size="15" class="text-red-500 mr-3 mt-1" />
            <div>
              <span class="text-red-600 font-medium">Alergias: </span>
              <ul class="list-disc list-inside ml-1 text-red-600">
                <li v-for="(alergia, index) in pacienteActual.alergias" :key="index">
                  {{ alergia }}
                </li>
              </ul>
            </div>
          </div>
        </div>

        <div class="space-y-3">
          <div class="flex items-center">
            <span class="text-gray-600 font-medium w-40">DNI:</span>
            <span>{{ pacienteActual.dni }}</span>
          </div>
          <div class="flex items-center">
            <span class="text-gray-600 font-medium w-40">Dirección:</span>
            <span>{{ pacienteActual.direccion }}</span>
          </div>
          <div class="flex items-center">
            <span class="text-gray-600 font-medium w-40">Grupo sanguíneo:</span>
            <span>{{ pacienteActual.grupoSanguineoNombre }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- Vista del historial médico -->
    <div v-if="vistaActual === 'historial'" class="bg-white rounded-lg shadow-md p-4">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-bold text-[var(--primary-color)]">Historial Clínico</h3>
        <div class="relative w-64">
          <Icon name="lucide:search" size="18" class="absolute left-3 top-2.5 text-[var(--primary-color)]" />
          <input v-model="busqueda" type="text" placeholder="Buscar en historial..."
            class="pl-10 pr-4 py-2 border border-[var(--primary-color)] outline-none rounded-md w-full shadow-md focus:ring-1 focus:ring-[var(--primary-color)]" />
        </div>
      </div>

      <div v-if="historialFiltrado.length > 0" class="space-y-4">
        <div v-for="registro in historialFiltrado" :key="registro.id"
          class="rounded-lg bg-[var(--card-color)] hover:bg-[var(--card-color2)] cursor-pointer transition shadow-md"
          @click="verDetalle(registro)">
          <div class="flex justify-between items-center p-4">
            <div>
              <div class="font-bold text-[var(--secondary-color)]">{{ formatearFecha(registro.fecha) }}</div>
              <div>{{ registro.doctor }} - {{ registro.especialidad }}</div>
            </div>
            <div class="flex items-center">
              <div class="mr-4">
                <div class="font-bold">{{ registro.procedimiento }}</div>
                <div v-if="registro.documentos.length > 0" class="flex items-center text-sm">
                  <Icon name="lucide:paperclip" size="14" class="mr-1" />
                  <span>{{ registro.documentos.length }} {{ registro.documentos.length === 1 ? 'adjunto' : 'adjuntos'
                  }}</span>
                </div>
              </div>
              <Icon name="lucide:chevron-right" size="20" class="text-gray-800" />
            </div>
          </div>
        </div>
      </div>

      <div v-else class="text-center py-10">
        <Icon name="lucide:file-text" size="48" class="mx-auto mb-4" />
        <p>No se encontraron registros que coincidan con la búsqueda.</p>
      </div>
    </div>

    <!-- Vista de detalle del registro -->
    <div v-if="vistaActual === 'detalle'" class="bg-white rounded-lg shadow-md">
      <div class="border-b border-gray-200 p-4 flex items-center justify-between">
        <button class="flex items-center text-[var(--secondary-color)] font-bold hover:text-[var(--primary-color)]"
          @click="vistaActual = 'historial'">
          <Icon name="lucide:arrow-left" size="16" class="mr-2" />
          Volver al historial
        </button>
        <button class="flex items-center text-[var(--secondary-color)] font-bold hover:text-[var(--primary-color)]"
          @click="editarRegistro(registro)">
          <Icon name="lucide:edit-2" size="16" class="mr-2" />
          Editar registro
        </button>
      </div>

      <div class="p-4">
        <div class="mb-4">
          <h3 class="text-lg font-bold">{{ registroSeleccionado?.procedimiento }}</h3>
          <div class="flex items-center mt-1 text-gray-600">
            <Icon name="lucide:calendar" size="16" class="mr-2" />
            <span>{{ formatearFecha(registroSeleccionado?.fecha) }}</span>
          </div>
        </div>

        <div class="grid grid-cols-1 lg:grid-cols-2 gap-6 mb-6">
          <div>
            <h4 class="font-bold mb-2">Información del procedimiento</h4>
            <div class="bg-[var(--card-color)] p-4 rounded-lg">
              <div class="mb-3">
                <span class="text-gray-500 text-sm">Doctor:</span>
                <p class="font-medium">{{ registroSeleccionado?.doctor }}</p>
              </div>
              <div class="mb-3">
                <span class="text-gray-500 text-sm">Especialidad:</span>
                <p class="font-medium">{{ registroSeleccionado?.areaNombre }}</p>
              </div>

              <div v-if="registroSeleccionado">
                <span class="text-gray-500 text-sm">Descripción:</span>
                <p class="mt-1">{{ registroSeleccionado.descripcion || "Sin descripción" }}</p>
              </div>
            </div>
          </div>

          <div>
            <h4 class="font-bold mb-2">Prescripción médica</h4>
            <div class="bg-[var(--card-color)] p-4 rounded-md">
              <pre
                class="whitespace-pre-wrap font-sans">{{ registroSeleccionado?.prescripcion || "Sin prescripción" }}</pre>
            </div>
          </div>
        </div>

        <div v-if="registroSeleccionado?.documentos?.length > 0">
          <h4 class="font-bold mb-2">Documentos e imágenes</h4>
          <div class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-4">
            <div v-for="documento in registroSeleccionado.documentos" :key="documento.id"
              class="border border-[var(--primary-color)] rounded-lg p-3 hover:bg-gray-50 cursor-pointer transition"
              @click="verDocumento(documento)">
              <div class="h-32 bg-[var(--card-color)] rounded flex items-center justify-center mb-2">
                <Icon :name="documento.tipo === 'imagen' ? 'lucide:image' : 'lucide:file-text'" size="48"
                  class="text-gray-400" />
              </div>
              <div class="text-sm font-bold mb-1 truncate">{{ documento.nombre }}</div>
              <div class="text-xs">{{ documento.descripcion }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Vista de documento -->
    <div v-if="vistaActual === 'documento'" class="bg-white rounded-lg shadow-md h-full flex flex-col">
      <div class="border-b border-gray-200 p-4 flex items-center justify-between">
        <button class="flex items-center text-[var(--secondary-color)] font-bold hover:text-[var(--primary-color)]"
          @click="vistaActual = 'detalle'">
          <Icon name="lucide:arrow-left" size="16" class="mr-2" />
          Volver al registro
        </button>
        <button class="flex items-center text-[var(--secondary-color)] font-bold hover:text-[var(--primary-color)]">
          <Icon name="lucide:download" size="16" class="mr-2" />
          Descargar
        </button>
      </div>

      <div class="p-6 flex-grow">
        <h3 class="text-lg font-bold  mb-4">{{ documentoSeleccionado?.nombre }}</h3>

        <div
          class="border border-[var(--primary-color)] rounded-lg p-4 flex-grow bg-gray-50 flex items-center justify-center">
          <div v-if="documentoSeleccionado?.tipo === 'imagen'" class="text-center">
            <div class="bg-white shadow rounded-lg p-2 inline-block mb-4">
              <img src="https://via.placeholder.com/600x400/e5e7eb/9ca3af?text=Vista+Previa"
                :alt="documentoSeleccionado.descripcion" class="max-w-full h-auto rounded" />
            </div>
            <p class="text-gray-600">Vista previa de la imagen: {{ documentoSeleccionado.nombre }}</p>
          </div>
          <div v-else class="text-center">
            <Icon name="lucide:file-text" size="96" class="mx-auto text-gray-300 mb-4" />
            <p class="text-gray-600">Vista previa del documento: {{ documentoSeleccionado?.nombre }}</p>
            <p class="text-gray-500 text-sm mt-2">Haz clic en "Descargar" para abrir el documento</p>
          </div>
        </div>
      </div>
    </div>

    <!-- Formulario de edición/nuevo registro -->
    <div v-if="vistaActual === 'editar' || vistaActual === 'nuevo'" class="bg-white rounded-lg shadow-md">
      <div class="border-b border-gray-200 p-4 flex items-center justify-between">
        <button class="flex items-center text-[var(--secondary-color)] font-bold hover:text-[var(--primary-color)]"
          @click="cancelarFormulario">
          <Icon name="lucide:x" size="16" class="mr-2" />
          Cancelar
        </button>
        <div class="font-bold text-base text-[var(--primary-color)]">
          {{ vistaActual === 'nuevo' ? 'Nuevo registro clínico' : 'Editar registro clínico' }}
        </div>
        <button class="flex items-center text-[var(--secondary-color)] font-bold hover:text-[var(--primary-color)]"
          @click="guardarFormulario">
          <Icon name="lucide:save" size="16" class="mr-2" />
          Guardar
        </button>
      </div>

      <div class="p-4">
        <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-4">
          <div>
            <label class="block font-bold mb-2">Fecha</label>
            <input
              v-model="formulario.fecha"
              type="date"
              class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]"/>
          </div>


          <div>
            <label class="block font-bold mb-2">Especialidad</label>
            <select
              v-model="formulario.areaId"
              class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]">
              <option disabled value="">Seleccionar especialidad</option>
              <option v-for="esp in especialidades" :key="esp.id" :value="esp.id">
                {{ esp.nombre }}
              </option>
            </select>
          </div>


          <div> 
            <label class="block font-bold mb-2">Tratamiento</label>
            <select
              v-model="formulario.tratamientoId"
              class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]">
              
              <option disabled value="">Seleccionar tratamiento</option>
              <option v-for="t in tratamientos" :key="t.id" :value="t.id">
                {{ t.nombre }}
              </option>
            </select>
          </div>


          <div>
            <label class="block font-bold mb-2">Doctor</label>
            <select
              v-model="formulario.doctorId"
              class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)]">
              <option disabled value="">Seleccionar doctor</option>
              <option v-for="doc in doctores" :key="doc.id" :value="doc.id">
               Dr(a). {{ doc.nombres }} {{ doc.apellidos }}
              </option>
            </select>
          </div>
        </div>

        <div class="mb-4">
          <label class="block font-bold mb-2">Descripciones/Observaciones</label>
          <textarea
              v-model="formulario.descripcion"
              placeholder="Descripción/Observación del procedimiento"
              class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)] h-24">
          </textarea>
        </div>

        <div class="mb-4">
          <label class="block font-bold mb-2">Prescripción</label>
          <textarea
            v-model="formulario.prescripcion"
            placeholder="Medicamentos e indicaciones"
            class="w-full border border-[var(--primary-color)] rounded-lg p-2 bg-white text-sm outline-none focus:ring-1 focus:ring-[var(--primary-color)] h-24">
          </textarea>
        </div>


        <div>
          <label class="block font-bold mb-2">Documentos adjuntos</label>
          <div class="border-2 border-[var(--primary-color)] border-dashed rounded-lg p-4 text-center cursor-pointer" @click.self.prevent="abrirSelector">
            <Icon name="lucide:paperclip" size="36" class="mx-auto text-gray-400 mb-2" />
            <p class="mb-2">Arrastra archivos aquí o haz clic para seleccionar</p>
            <button type="button" @click.prevent="abrirSelector"
              class="bg-gray-100 hover:bg-gray-200 px-4 py-2 rounded-lg transition">
              Seleccionar archivos
            </button>

            <p class="text-xs text-gray-700 mt-2">
              Formatos permitidos: PDF, JPG, PNG (Máx. 10MB)
            </p>

            <!-- input oculto -->
            <input
              type="file"
              ref="inputArchivo"
              multiple
              accept=".pdf,.jpg,.jpeg,.png"
              class="hidden"
              @change="handleArchivos"/>

            <!-- lista de archivos -->
              <ul class="mt-3 text-left text-sm text-gray-800 space-y-1">
                <li
                  v-for="(archivo, i) in archivosSeleccionados"
                  :key="i"
                  class="flex items-center justify-between border px-3 py-1 rounded">
                  <span>📎 {{ archivo.name }} — {{ (archivo.size / 1024 / 1024).toFixed(2) }} MB</span>
                  <button
                    @click="eliminarArchivo(i)"
                    class="text-red-500 hover:text-red-700 text-sm font-semibold">
                    ✖
                  </button>
                </li>
              </ul>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>



<script setup>
import { ref, onMounted } from 'vue'
import IconUser from '~/assets/icons/user.svg';
import IconCalendar from '~/assets/icons/calendar.svg';
import { useRoute } from 'vue-router'
import { differenceInYears } from 'date-fns'
import { computed } from 'vue'

// Datos reactivos
const vistaActual = ref('historial')
const registroSeleccionado = ref(null)
const documentoSeleccionado = ref(null)
const busqueda = ref('')
const route = useRoute()
const pacienteId = route.query.id
const pacienteActual = ref({})
const doctores = ref([])
const especialidades = ref([])
const inputArchivo = ref(null)
const archivosSeleccionados = ref([])
const areaSeleccionada = ref(null);
const historial = ref([]);
const token = localStorage.getItem('token');
const tratamientos = ref([])





const abrirSelector = () => {
  inputArchivo.value?.click()
}

const handleArchivos = (e) => {
  const archivos = Array.from(e.target.files)
  const permitidos = ['application/pdf', 'image/jpeg', 'image/png']

  const nuevos = archivos.filter(a => {
    const esValido = permitidos.includes(a.type) && a.size <= 10 * 1024 * 1024
    if (!esValido) {
      alert(`Archivo no permitido o muy grande: ${a.name}`)
    }
    return esValido
  })

  // Ahora sí acumulamos correctamente
  archivosSeleccionados.value.push(...nuevos)

  // Limpiar input
  e.target.value = ''
}




// Cargar lista de odontólogos/especialidades/fecha

const hoyLocal = () => {
  const date = new Date()
  date.setMinutes(date.getMinutes() - date.getTimezoneOffset())
  return date.toISOString().split('T')[0]
}


const cargarEspecialidades = async () => { 
  try {
    const token = localStorage.getItem('token');
    
    const res = await fetch('http://localhost:8080/api/areas', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    });

    if (!res.ok) throw new Error('Error al obtener especialidades');
    especialidades.value = await res.json();
  } catch (e) {
    console.error('Error al cargar especialidades:', e);
  }
}


const cargarDoctores = async () => {
  try {
    const token = localStorage.getItem('token');

    const res = await fetch('http://localhost:8080/api/usuarios/odontologos', {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });

    if (!res.ok) throw new Error('No se pudieron obtener los odontólogos');
    doctores.value = await res.json();
  } catch (error) {
    console.error('Error al cargar doctores:', error);
  }
};



onMounted(async () => {
  if (!pacienteId) return;

  const token = localStorage.getItem('token');
  if (!token) {
    alert("No hay token. Inicie sesión nuevamente.");
    return;
  }

  await cargarDoctores();
  await cargarEspecialidades();
  await cargarTratamientos();

  //Cargar datos del paciente
  try {
    const res = await fetch(`http://localhost:8080/api/pacientes/${pacienteId}`, {
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });

    if (!res.ok) throw new Error("Error al obtener paciente");

    const data = await res.json();

    if (typeof data.alergias === 'string') {
      data.alergias = data.alergias.split(',').map(a => a.trim());
    }

    pacienteActual.value = data;
  } catch (error) {
    console.error("Error al obtener el paciente:", error);
    alert("No se pudo cargar los datos del paciente.");
  }

  //Cargar historial clínico
  try {
    const respuesta = await fetch(`http://localhost:8080/api/historiales/paciente/dto/${pacienteId}`, {
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });

    if (!respuesta.ok) throw new Error("Error al obtener historial");

    const data = await respuesta.json();

    historialMedico.value = data.map(registro => ({
  ...registro,
      doctor: registro.usuarioNombre ?? "Sin nombre",
      especialidad: registro.areaNombre ?? "Sin especialidad",
      observaciones: registro.descripcion ?? "",
      documentos: registro.archivos ?? []
    }));
  } catch (error) {
    console.error("Error al obtener el historial:", error);
    alert("No se pudo cargar el historial del paciente.");
  }
});



const edadActual = computed(() => {
  if (!pacienteActual.value.fechaNacimiento) return ''
  return differenceInYears(new Date(), new Date(pacienteActual.value.fechaNacimiento))
})



const cargarTratamientos = async () => {
  try {
    const token = localStorage.getItem('token');
    const res = await fetch('http://localhost:8080/api/tratamientos', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    });

    if (!res.ok) throw new Error('Error al obtener tratamientos');
    tratamientos.value = await res.json();
  } catch (e) {
    console.error('Error al cargar tratamientos:', e);
  }
};



// Historial médico
const historialMedico = ref([]);
  

// Formulario reactivo
const formulario = ref({
  fecha: hoyLocal,
  doctorId: "",
  areaId: "",
  descripcion: "",
  prescripcion: "",
  pacienteId:"",
  usuarioId:"",
  tratamientoId: ""
})

const modoEdicion = ref(false);
const registroEnEdicion = ref(null);

onMounted(() => {
  formulario.value.pacienteId = route.query.id;
});


// Computed para filtrar historial
const historialFiltrado = computed(() => {
  if (!busqueda.value) return historialMedico.value

  const terminoBusqueda = busqueda.value.toLowerCase()

  return historialMedico.value.filter(registro => {
    return (
      (registro.doctor ?? "").toLowerCase().includes(termino) ||
      (registro.especialidad ?? "").toLowerCase().includes(termino) ||
      (registro.procedimiento ?? "").toLowerCase().includes(termino) ||
      (registro.observaciones ?? "").toLowerCase().includes(termino) ||
      (registro.fecha ?? "").includes(termino)

    )
  })
})

// Métodos
const formatearFecha = (fechaStr) => {
  const fecha = new Date(fechaStr)
  return fecha.toLocaleDateString('es-ES', {
    day: 'numeric',
    month: 'long',
    year: 'numeric'
  })
}

const abrirFormularioNuevo = () => {
  registroSeleccionado.value = null;
  formulario.value = {
    fecha: new Date().toISOString().split('T')[0],
    doctorId: "",
    procedimiento: "",
    descripcion: "",
    prescripcion: ""
  }
  vistaActual.value = 'nuevo'
}


const formData = new FormData();
formData.append(
  "datos", 
  new Blob([JSON.stringify(formulario)], { type: "application/json" })
);

archivosSeleccionados.value.forEach((file) => {
  formData.append("archivos", file);
});




const verDetalle = (registro) => {
  registroSeleccionado.value = registro
  vistaActual.value = 'detalle'
}

const editarRegistro = () => {
  if (registroSeleccionado.value) {
    formulario.value = {
      fecha: registroSeleccionado.value.fecha,
      doctorId: registroSeleccionado.value.usuarioId || "",
      areaId: registroSeleccionado.value.areaId || "",
      tratamientoId: registroSeleccionado.value.tratamientoId || "",
      descripcion: registroSeleccionado.value.descripcion,
      prescripcion: registroSeleccionado.value.prescripcion,
      pacienteId: route.query.id,
      usuarioId: registroSeleccionado.value.usuarioId || ""
    };
    registroEnEdicion.value = registroSeleccionado.value.id;
    modoEdicion.value = true;
    vistaActual.value = 'nuevo';
  }
};


const verDocumento = (documento) => {
  documentoSeleccionado.value = documento
  vistaActual.value = 'documento'
}

const cancelarFormulario = () => {
  if (vistaActual.value === 'nuevo') {
    vistaActual.value = 'historial'
  } else {
    vistaActual.value = 'detalle'
  }
}

const eliminarArchivo = (index) => {
  archivosSeleccionados.value.splice(index, 1)
}


const guardarFormulario = async () => {
  formulario.value.pacienteId = route.query.id;
  formulario.value.usuarioId = formulario.value.doctorId;

  const token = localStorage.getItem('token');

  const formData = new FormData();
  formData.append(
    "datos",
    new Blob([JSON.stringify(formulario.value)], { type: "application/json" })
  );

  archivosSeleccionados.value.forEach((file) => {
    formData.append("archivos", file);
  });

  try {
    const url = registroEnEdicion.value
      ? `http://localhost:8080/api/historiales/${registroEnEdicion.value}`
      : "http://localhost:8080/api/historiales";

    const metodo = registroEnEdicion.value ? "PUT" : "POST";

    const response = await fetch(url, {
      method: metodo,
      headers: {
        'Authorization': `Bearer ${token}`
      },
      body: formData
    });

    if (!response.ok) {
      throw new Error("No se pudo guardar el historial");
    }

    console.log(
      registroEnEdicion.value
        ? "Historial actualizado con éxito"
        : "Historial guardado con éxito"
    );

    vistaActual.value = "historial";
    registroEnEdicion.value = null;
    modoEdicion.value = false;
  } catch (error) {
    console.error("Error al enviar datos:", error);
    alert("Error al guardar el historial.");
  }
};



// ---------------------------------------------------
import { APP_NAME } from '~/constants/general';

const config = useRuntimeConfig();
const baseUrl = config.public.baseUrl;

const pageTitle = 'Historial Clínico | ' + APP_NAME;
const pageUrl = `${baseUrl}/historial-clinico`;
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