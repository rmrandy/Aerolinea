# Backend Aerolínea

Este es el backend para la aplicación de Aerolínea, configurado con las mismas tecnologías que el proyecto original pero sin las entidades específicas.

## Tecnologías Utilizadas

- **Java 23**: Lenguaje de programación principal
- **Maven**: Gestor de dependencias y build tool
- **Hibernate 6.6.6**: ORM para la persistencia de datos
- **Oracle Database**: Base de datos principal
- **Jakarta Mail**: Para el envío de correos electrónicos
- **Jackson**: Para el manejo de JSON
- **JUnit 5**: Para testing

## Configuración

### Requisitos Previos

1. **Java 23**: Asegúrate de tener Java 23 instalado
2. **Maven**: Instala Maven para gestionar las dependencias
3. **Oracle Database**: Configura la conexión a la base de datos Oracle

### Configuración de la Base de Datos

El archivo `src/main/resources/hibernate.cfg.xml` contiene la configuración de la base de datos:

```xml
<property name="hibernate.connection.url">jdbc:oracle:thin:@//64.225.58.196:1521/XEPDB1</property>
<property name="hibernate.connection.username">USUARIO</property>
<property name="hibernate.connection.password">user123</property>
```

**Importante**: Actualiza estas credenciales según tu configuración de base de datos.

### Configuración de Correo

El archivo `src/main/resources/mail.properties` contiene la configuración para el envío de correos:

```properties
mail.smtp.host=smtp.gmail.com
mail.smtp.port=587
mail.sender.email=tu-email@gmail.com
mail.sender.password=tu-contraseña-de-aplicación
```

**Importante**: Actualiza las credenciales de correo según tu configuración.

## Compilación y Ejecución

### Compilar el Proyecto

```bash
mvn clean compile
```

### Ejecutar el Servidor

```bash
mvn exec:java -Dexec.mainClass="com.sources.app.App"
```

O directamente con Java:

```bash
java -cp target/classes com.sources.app.App
```

### Ejecutar Tests

```bash
mvn test
```

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/sources/app/
│   │       ├── App.java                 # Clase principal
│   │       ├── dao/                     # Data Access Objects
│   │       ├── handlers/                # Manejadores HTTP
│   │       └── util/                    # Clases de utilidad
│   │           ├── HibernateUtil.java   # Configuración de Hibernate
│   │           └── HttpClientUtil.java  # Utilidades HTTP
│   └── resources/
│       ├── hibernate.cfg.xml           # Configuración de Hibernate
│       └── mail.properties             # Configuración de correo
└── test/
    └── java/                           # Tests unitarios
```

## Endpoints Disponibles

- `GET /`: Mensaje de bienvenida
- `GET /health`: Estado del servidor

## Agregar Entidades

Para agregar nuevas entidades:

1. Crea la clase de entidad en `src/main/java/com/sources/app/entities/`
2. Agrega el mapping en `src/main/resources/hibernate.cfg.xml`
3. Crea el DAO correspondiente en `src/main/java/com/sources/app/dao/`
4. Crea el handler en `src/main/java/com/sources/app/handlers/`
5. Registra el handler en `App.java`

## Notas Importantes

- El servidor solicita el puerto al iniciar (por defecto 8080)
- Se configura automáticamente la IP externa del servidor
- Los headers CORS están configurados para permitir peticiones desde cualquier origen
- La configuración de Hibernate está en modo `update` para desarrollo
