# 🛩️ Aerolínea - Sistema de Gestión

Sistema completo de gestión de aerolínea con frontend en Vue.js y backend en Java.

## 🚀 Inicio Rápido

### Opción 1: Script Automático (Recomendado)

```bash
# Inicializar la base de datos con datos dummy (solo la primera vez)
./init-database.sh

# Ejecutar el script que detecta IP y configura puertos automáticamente
./start-services.sh
```

El script te pedirá:
- Puerto para el backend (predeterminado: 8080)
- Puerto para el frontend (predeterminado: 5173)

### Opción 2: Inicio Manual

#### Backend
```bash
cd back
mvn exec:java -Dexec.mainClass="com.sources.app.App"
```

#### Frontend
```bash
cd front/Aerolinea
npm run dev -- --host 0.0.0.0 --port 5173
```

## 📋 Requisitos

- **Java 23** o superior
- **Node.js 18** o superior
- **Maven** 3.6 o superior
- **npm** o **yarn**

## 🔧 Configuración

### Variables de Entorno

El sistema usa las siguientes variables de entorno:

- `VITE_BACKEND_URL`: URL del backend (ej: http://192.168.1.100:8080)
- `VITE_FRONTEND_URL`: URL del frontend (ej: http://192.168.1.100:5173)

### Detección Automática de IP

El script `start-services.sh` detecta automáticamente tu IP local y la configura para ambos servicios.

## 🌐 Endpoints Disponibles

### Backend APIs

#### APIs Dummy
- `GET /api/test` - Prueba de conexión
- `GET /api/flights` - Datos dummy de vuelos
- `GET /api/users` - Datos dummy de usuarios
- `GET /health` - Estado del servidor

#### APIs de Gestión de Usuarios
- `POST /api/usuarios/registro` - Registro de nuevos usuarios
- `POST /api/usuarios/login` - Login de usuarios
- `GET /api/usuarios` - Listar todos los usuarios (solo administradores)
- `GET /api/usuarios/estadisticas` - Estadísticas de usuarios (solo administradores)
- `POST /api/usuarios/verificar-email` - Verificar email con token

### Frontend

- **Gestión de Usuarios**: Sistema completo de registro, login y administración
  - Registro con validación de captcha
  - Login con diferentes tipos de usuario
  - Listado de usuarios (solo administradores)
  - Estadísticas de usuarios (solo administradores)
- **Prueba de Conexión**: Componente para probar las APIs del backend
- **Interfaz Responsiva**: Diseño moderno y adaptable

## 🛠️ Desarrollo

### Estructura del Proyecto

```
Aerolinea/
├── back/                    # Backend Java
│   ├── src/main/java/
│   │   └── com/sources/app/
│   │       ├── App.java
│   │       ├── handlers/
│   │       └── util/
│   └── pom.xml
├── front/Aerolinea/         # Frontend Vue.js
│   ├── src/
│   │   ├── components/
│   │   ├── views/
│   │   └── config/
│   └── package.json
└── start-services.sh        # Script de inicio
```

### Comandos Útiles

```bash
# Compilar backend
cd back && mvn clean compile

# Instalar dependencias del frontend
cd front/Aerolinea && npm install

# Ejecutar tests del backend
cd back && mvn test

# Ejecutar tests del frontend
cd front/Aerolinea && npm run test
```

## 🔍 Solución de Problemas

### Puerto ya en uso
Si el puerto está ocupado, el script te permitirá elegir otro puerto.

### Problemas de conectividad
- Verifica que el firewall no esté bloqueando los puertos
- Asegúrate de que ambos servicios estén ejecutándose
- Revisa la consola del navegador para errores de CORS

### Backend no inicia
- Verifica que Java 23 esté instalado: `java -version`
- Asegúrate de que Maven esté instalado: `mvn -version`
- Revisa los logs de error en la consola

### Frontend no inicia
- Verifica que Node.js esté instalado: `node -v`
- Instala las dependencias: `npm install`
- Revisa que el puerto no esté ocupado

## 📝 Notas

- **Base de Datos**: Oracle Database en `34.72.15.145:1521/XE`
- **Datos Dummy**: Se incluyen usuarios de prueba para todas las categorías
- **Tipos de Usuario**:
  - **Administrador**: Acceso completo al sistema
  - **Empleado**: Acceso limitado a funciones administrativas
  - **Webservice**: Para integraciones con APIs externas
  - **Visitante Anónimo**: Solo puede consultar información
  - **Visitante Registrado**: Puede hacer reservaciones y comentarios
- **Seguridad**: Captcha implementado para registro (código: 1234)
- **CORS**: Configurado para permitir peticiones desde cualquier origen
- **Detección de IP**: Automática para facilitar el desarrollo

## 🤝 Contribución

1. Fork el proyecto
2. Crea una rama para tu feature
3. Commit tus cambios
4. Push a la rama
5. Abre un Pull Request
