// Configuración del backend
export const BACKEND_CONFIG = {
  // Usar variable de entorno o IP por defecto
  BASE_URL: import.meta.env.VITE_BACKEND_URL || 'http://172.16.56.217:8080',
  TIMEOUT: 10000, // 10 segundos
  RETRY_ATTEMPTS: 3
}

// Función para obtener la URL del backend
export const getBackendUrl = (endpoint: string = ''): string => {
  const baseUrl = BACKEND_CONFIG.BASE_URL.replace(/\/$/, '') // Remover trailing slash
  const cleanEndpoint = endpoint.replace(/^\//, '') // Remover leading slash
  return `${baseUrl}/${cleanEndpoint}`
}

// Función para hacer peticiones al backend
export const backendRequest = async (
  endpoint: string,
  options: RequestInit = {}
): Promise<Response> => {
  const url = getBackendUrl(endpoint)
  
  const defaultOptions: RequestInit = {
    headers: {
      'Content-Type': 'application/json',
      ...options.headers
    },
    ...options
  }

  return fetch(url, defaultOptions)
}

// Función para obtener datos JSON del backend
export const getBackendData = async <T>(endpoint: string): Promise<T> => {
  const response = await backendRequest(endpoint)
  
  if (!response.ok) {
    throw new Error(`HTTP ${response.status}: ${response.statusText}`)
  }
  
  return response.json()
}

// Función para enviar datos al backend
export const postBackendData = async <T>(
  endpoint: string,
  data: any
): Promise<T> => {
  const response = await backendRequest(endpoint, {
    method: 'POST',
    body: JSON.stringify(data)
  })
  
  if (!response.ok) {
    throw new Error(`HTTP ${response.status}: ${response.statusText}`)
  }
  
  return response.json()
}
