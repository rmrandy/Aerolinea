<template>
  <div class="main-container">
    <!-- Header de Aerolínea -->
    <header class="airline-header">
      <div class="airline-header-content">
        <div class="airline-logo">
          <div class="airline-logo-icon">✈️</div>
          <div class="airline-logo-text">SkyWings Airlines</div>
        </div>
        <nav class="airline-nav">
          <a href="#" class="airline-nav-item">Inicio</a>
          <a href="#" class="airline-nav-item">Vuelos</a>
          <a href="#" class="airline-nav-item">Reservas</a>
          <a href="#" class="airline-nav-item">Contacto</a>
        </nav>
      </div>
    </header>

    <div class="airline-card">
      <div class="airline-card-header">
        <div class="airline-card-icon">👥</div>
        <h2 class="airline-card-title">Gestión de Usuarios</h2>
      </div>
      
      <!-- Tabs de navegación -->
      <div class="airline-tabs">
        <button 
          @click="activeTab = 'login'" 
          :class="{ active: activeTab === 'login' }"
          class="airline-tab"
        >
          ✈️ Iniciar Sesión
        </button>
        <button 
          @click="activeTab = 'register'" 
          :class="{ active: activeTab === 'register' }"
          class="airline-tab"
        >
          📝 Registrarse
        </button>
        <button 
          @click="activeTab = 'list'" 
          :class="{ active: activeTab === 'list' }"
          class="airline-tab"
          v-if="isAdmin"
        >
          📋 Listar Usuarios
        </button>
        <button 
          @click="activeTab = 'stats'" 
          :class="{ active: activeTab === 'stats' }"
          class="airline-tab"
          v-if="isAdmin"
        >
          📊 Estadísticas
        </button>
      </div>
    </div>

    <!-- Tab de Login -->
    <div v-if="activeTab === 'login'" class="airline-card">
      <div class="airline-card-header">
        <div class="airline-card-icon">🔐</div>
        <h3 class="airline-card-title">Iniciar Sesión</h3>
      </div>
      <form @submit.prevent="login" class="airline-form">
        <div class="airline-form-group">
          <label for="loginEmail" class="airline-form-label">Email:</label>
          <input 
            type="email" 
            id="loginEmail" 
            v-model="loginForm.email" 
            required 
            class="airline-form-input"
            placeholder="tu@email.com"
          >
        </div>
        
        <div class="airline-form-group">
          <label for="loginPassword" class="airline-form-label">Contraseña:</label>
          <input 
            type="password" 
            id="loginPassword" 
            v-model="loginForm.password" 
            required 
            class="airline-form-input"
            placeholder="••••••••"
          >
        </div>
        
        <button type="submit" :disabled="loading" class="airline-btn airline-btn-primary">
          {{ loading ? '🔄 Iniciando sesión...' : '✈️ Iniciar Sesión' }}
        </button>
      </form>
    </div>

    <!-- Tab de Registro -->
    <div v-if="activeTab === 'register'" class="airline-card">
      <div class="airline-card-header">
        <div class="airline-card-icon">📝</div>
        <h3 class="airline-card-title">Registrarse</h3>
      </div>
      <form @submit.prevent="register" class="airline-form">
        <div class="airline-form-row">
          <div class="airline-form-group">
            <label for="nombres" class="airline-form-label">Nombres:</label>
            <input 
              type="text" 
              id="nombres" 
              v-model="registerForm.nombres" 
              required 
              class="airline-form-input"
              placeholder="Juan"
            >
          </div>
          
          <div class="airline-form-group">
            <label for="apellidos" class="airline-form-label">Apellidos:</label>
            <input 
              type="text" 
              id="apellidos" 
              v-model="registerForm.apellidos" 
              required 
              class="airline-form-input"
              placeholder="Pérez"
            >
          </div>
        </div>
        
        <div class="airline-form-group">
          <label for="email" class="airline-form-label">Email:</label>
          <input 
            type="email" 
            id="email" 
            v-model="registerForm.email" 
            required 
            class="airline-form-input"
            placeholder="juan.perez@email.com"
          >
        </div>
        
        <div class="airline-form-group">
          <label for="password" class="airline-form-label">Contraseña:</label>
          <input 
            type="password" 
            id="password" 
            v-model="registerForm.password" 
            required 
            class="airline-form-input"
            placeholder="••••••••"
          >
        </div>
        
        <div class="airline-form-row">
          <div class="airline-form-group">
            <label for="edad" class="airline-form-label">Edad:</label>
            <input 
              type="number" 
              id="edad" 
              v-model="registerForm.edad" 
              min="18" 
              max="120" 
              class="airline-form-input"
              placeholder="25"
            >
          </div>
          
          <div class="airline-form-group">
            <label for="paisOrigen" class="airline-form-label">País de Origen:</label>
            <input 
              type="text" 
              id="paisOrigen" 
              v-model="registerForm.paisOrigen" 
              class="airline-form-input"
              placeholder="México"
            >
          </div>
        </div>
        
        <div class="airline-form-group">
          <label for="numeroPasaporte" class="airline-form-label">Número de Pasaporte:</label>
          <input 
            type="text" 
            id="numeroPasaporte" 
            v-model="registerForm.numeroPasaporte" 
            class="airline-form-input"
            placeholder="MEX123456"
          >
        </div>
        
        <div class="airline-form-group">
          <label for="captcha" class="airline-form-label">Captcha (Ingrese: 1234):</label>
          <input 
            type="text" 
            id="captcha" 
            v-model="registerForm.captcha" 
            required 
            class="airline-form-input"
            placeholder="1234"
          >
        </div>
        
        <button type="submit" :disabled="loading" class="airline-btn airline-btn-primary">
          {{ loading ? '🔄 Registrando...' : '✈️ Registrarse' }}
        </button>
      </form>
    </div>

    <!-- Tab de Lista de Usuarios -->
    <div v-if="activeTab === 'list'" class="airline-card">
      <div class="airline-card-header">
        <div class="airline-card-icon">📋</div>
        <h3 class="airline-card-title">Lista de Usuarios</h3>
      </div>
      <button @click="loadUsers" :disabled="loading" class="airline-btn airline-btn-secondary">
        {{ loading ? '🔄 Cargando...' : '📊 Cargar Usuarios' }}
      </button>
      
      <div v-if="users.length > 0" class="users-table">
        <table class="airline-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Email</th>
              <th>Nombres</th>
              <th>Apellidos</th>
              <th>Tipo</th>
              <th>País</th>
              <th>Activo</th>
              <th>Verificado</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="user in users" :key="user.id">
              <td>{{ user.id }}</td>
              <td>{{ user.email }}</td>
              <td>{{ user.nombres }}</td>
              <td>{{ user.apellidos }}</td>
              <td>
                <span :class="getTipoUsuarioClass(user.tipoUsuario)">
                  {{ user.tipoUsuario }}
                </span>
              </td>
              <td>{{ user.paisOrigen || '-' }}</td>
              <td>
                <span :class="user.activo ? 'status-active' : 'status-inactive'">
                  {{ user.activo ? '✅ Sí' : '❌ No' }}
                </span>
              </td>
              <td>
                <span :class="user.emailVerificado ? 'status-active' : 'status-inactive'">
                  {{ user.emailVerificado ? '✅ Sí' : '❌ No' }}
                </span>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
      
      <div v-else-if="!loading" class="no-data">
        <div class="airline-card">
          <div class="airline-card-header">
            <div class="airline-card-icon">📭</div>
            <h3 class="airline-card-title">No hay usuarios para mostrar</h3>
          </div>
        </div>
      </div>
    </div>

    <!-- Tab de Estadísticas -->
    <div v-if="activeTab === 'stats'" class="airline-card">
      <div class="airline-card-header">
        <div class="airline-card-icon">📊</div>
        <h3 class="airline-card-title">Estadísticas de Usuarios</h3>
      </div>
      <button @click="loadStats" :disabled="loading" class="airline-btn airline-btn-secondary">
        {{ loading ? '🔄 Cargando...' : '📈 Cargar Estadísticas' }}
      </button>
      
      <div v-if="stats" class="airline-stats">
        <div class="airline-stat-card">
          <p class="airline-stat-number">{{ stats.totalUsuarios }}</p>
          <h4 class="airline-stat-label">Total Usuarios</h4>
        </div>
        <div class="airline-stat-card">
          <p class="airline-stat-number">{{ stats.administradores }}</p>
          <h4 class="airline-stat-label">Administradores</h4>
        </div>
        <div class="airline-stat-card">
          <p class="airline-stat-number">{{ stats.empleados }}</p>
          <h4 class="airline-stat-label">Empleados</h4>
        </div>
        <div class="airline-stat-card">
          <p class="airline-stat-number">{{ stats.visitantesRegistrados }}</p>
          <h4 class="airline-stat-label">Visitantes Registrados</h4>
        </div>
        <div class="airline-stat-card">
          <p class="airline-stat-number">{{ stats.webservices }}</p>
          <h4 class="airline-stat-label">Webservices</h4>
        </div>
      </div>
    </div>

    <!-- Mensajes de resultado -->
    <div v-if="message" :class="['airline-message', messageType]">
      {{ messageType === 'success' ? '✅' : '❌' }} {{ message }}
    </div>

    <!-- Información del usuario logueado -->
    <div v-if="currentUser" class="airline-user-info">
      <h4>👤 Usuario Actual</h4>
      <p><strong>Nombre:</strong> {{ currentUser.nombres }} {{ currentUser.apellidos }}</p>
      <p><strong>Email:</strong> {{ currentUser.email }}</p>
      <p><strong>Tipo:</strong> 
        <span :class="getTipoUsuarioClass(currentUser.tipoUsuario)">
          {{ currentUser.tipoUsuario }}
        </span>
      </p>
      <p><strong>Puede hacer reservaciones:</strong> {{ currentUser.puedeHacerReservaciones ? '✅ Sí' : '❌ No' }}</p>
      <p><strong>Puede dejar comentarios:</strong> {{ currentUser.puedeDejarComentarios ? '✅ Sí' : '❌ No' }}</p>
      <button @click="logout" class="airline-btn airline-btn-danger">🚪 Cerrar Sesión</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { getBackendData, postBackendData } from '../config/backend'

const activeTab = ref('login')
const loading = ref(false)
const message = ref('')
const messageType = ref('success')
const currentUser = ref(null)
const users = ref([])
const stats = ref(null)

// Formularios
const loginForm = ref({
  email: '',
  password: ''
})

const registerForm = ref({
  email: '',
  password: '',
  nombres: '',
  apellidos: '',
  edad: null,
  paisOrigen: '',
  numeroPasaporte: '',
  captcha: ''
})

// Computed properties
const isAdmin = computed(() => {
  return currentUser.value?.tipoUsuario === 'ADMINISTRADOR'
})

// Métodos
const showMessage = (msg: string, type: 'success' | 'error' = 'success') => {
  message.value = msg
  messageType.value = type
  setTimeout(() => {
    message.value = ''
  }, 5000)
}

const login = async () => {
  loading.value = true
  try {
    const response = await postBackendData('/api/usuarios/login', loginForm.value)
    currentUser.value = response.data
    showMessage('Login exitoso')
    activeTab.value = 'list'
  } catch (error) {
    showMessage(error.message, 'error')
  } finally {
    loading.value = false
  }
}

const register = async () => {
  loading.value = true
  try {
    const response = await postBackendData('/api/usuarios/registro', registerForm.value)
    showMessage('Usuario registrado exitosamente')
    
    // Limpiar formulario
    registerForm.value = {
      email: '',
      password: '',
      nombres: '',
      apellidos: '',
      edad: null,
      paisOrigen: '',
      numeroPasaporte: '',
      captcha: ''
    }
    
    // Cambiar a tab de login
    activeTab.value = 'login'
  } catch (error) {
    showMessage(error.message, 'error')
  } finally {
    loading.value = false
  }
}

const logout = () => {
  currentUser.value = null
  showMessage('Sesión cerrada')
  activeTab.value = 'login'
}

const loadUsers = async () => {
  loading.value = true
  try {
    const response = await getBackendData('/api/usuarios')
    users.value = response.data
  } catch (error) {
    showMessage(error.message, 'error')
  } finally {
    loading.value = false
  }
}

const loadStats = async () => {
  loading.value = true
  try {
    const response = await getBackendData('/api/usuarios/estadisticas')
    stats.value = response.data
  } catch (error) {
    showMessage(error.message, 'error')
  } finally {
    loading.value = false
  }
}

const getTipoUsuarioClass = (tipo: string) => {
  const classes = {
    'ADMINISTRADOR': 'airline-badge airline-badge-admin',
    'EMPLEADO': 'airline-badge airline-badge-employee',
    'WEBSERVICE': 'airline-badge airline-badge-webservice',
    'VISITANTE_REGISTRADO': 'airline-badge airline-badge-visitor',
    'VISITANTE_ANONIMO': 'airline-badge airline-badge-anonymous'
  }
  return classes[tipo] || 'airline-badge'
}
</script>

<style scoped>
/* Estilos específicos del componente */
.users-table {
  margin-top: 20px;
  overflow-x: auto;
}

.no-data {
  text-align: center;
  padding: 40px;
  color: var(--gray-500);
  font-style: italic;
}

.status-active {
  color: var(--success-color);
  font-weight: bold;
}

.status-inactive {
  color: var(--danger-color);
  font-weight: bold;
}
</style>
