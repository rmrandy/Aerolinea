<template>
  <div class="airline-card">
    <div class="airline-card-header">
      <div class="airline-card-icon">🔧</div>
      <h2 class="airline-card-title">Prueba de Conexión con Backend</h2>
    </div>
    
    <div class="test-buttons">
      <button @click="testConnection" :disabled="loading" class="airline-btn airline-btn-primary">
        {{ loading ? '🔄 Probando...' : '🔗 Probar Conexión' }}
      </button>
      
      <button @click="getFlights" :disabled="loading" class="airline-btn airline-btn-secondary">
        {{ loading ? '🔄 Cargando...' : '✈️ Obtener Vuelos' }}
      </button>
      
      <button @click="getUsers" :disabled="loading" class="airline-btn airline-btn-secondary">
        {{ loading ? '🔄 Cargando...' : '👥 Obtener Usuarios' }}
      </button>
    </div>

    <div v-if="result" class="airline-card">
      <div class="airline-card-header">
        <div class="airline-card-icon">✅</div>
        <h3 class="airline-card-title">Resultado:</h3>
      </div>
      <pre>{{ JSON.stringify(result, null, 2) }}</pre>
    </div>

    <div v-if="error" class="airline-message error">
      ❌ Error: {{ error }}
    </div>

    <div class="airline-user-info">
      <h4>📊 Estado del Sistema</h4>
      <p><strong>Estado del servidor:</strong> {{ serverStatus }}</p>
      <p><strong>URL del backend:</strong> {{ backendUrl }}</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { BACKEND_CONFIG, getBackendData } from '../config/backend'

const loading = ref(false)
const result = ref(null)
const error = ref('')
const serverStatus = ref('Desconocido')
const backendUrl = ref(BACKEND_CONFIG.BASE_URL)

const testConnection = async () => {
  loading.value = true
  error.value = ''
  result.value = null
  
  try {
    const data = await getBackendData('/api/test')
    result.value = data
    serverStatus.value = 'Conectado'
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Error desconocido'
    serverStatus.value = 'Error de conexión'
  } finally {
    loading.value = false
  }
}

const getFlights = async () => {
  loading.value = true
  error.value = ''
  result.value = null
  
  try {
    const data = await getBackendData('/api/flights')
    result.value = data
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Error desconocido'
  } finally {
    loading.value = false
  }
}

const getUsers = async () => {
  loading.value = true
  error.value = ''
  result.value = null
  
  try {
    const data = await getBackendData('/api/users')
    result.value = data
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Error desconocido'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.test-buttons {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.result pre {
  white-space: pre-wrap;
  word-wrap: break-word;
  font-family: 'Courier New', monospace;
  font-size: 12px;
  background: var(--gray-50);
  padding: 1rem;
  border-radius: var(--border-radius);
  border: 1px solid var(--gray-200);
}
</style>
