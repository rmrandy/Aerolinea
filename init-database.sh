#!/bin/bash

# Script para inicializar la base de datos con datos dummy

echo "🗄️  Inicializando base de datos con datos dummy..."
echo "=================================================="

# Verificar que estamos en el directorio correcto
if [ ! -d "back" ]; then
    echo "❌ Error: Debes ejecutar este script desde el directorio raíz del proyecto"
    exit 1
fi

# Compilar el proyecto
echo "🔧 Compilando el proyecto..."
cd back
mvn clean compile

if [ $? -ne 0 ]; then
    echo "❌ Error al compilar el proyecto"
    exit 1
fi

# Ejecutar la inicialización de datos
echo "📊 Ejecutando inicialización de datos..."
mvn exec:java -Dexec.mainClass="com.sources.app.util.DataInitializer"

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Base de datos inicializada exitosamente!"
    echo ""
    echo "📋 Datos creados:"
    echo "   - 2 Administradores"
    echo "   - 3 Empleados"
    echo "   - 2 Webservices"
    echo "   - 10 Visitantes Registrados"
    echo ""
    echo "🔑 Credenciales de prueba:"
    echo "   Administrador: admin@aerolinea.com / admin123"
    echo "   Empleado: empleado1@aerolinea.com / emp123"
    echo "   Cliente: cliente1@email.com / cliente123"
    echo ""
    echo "🎯 Captcha para registro: 1234"
else
    echo "❌ Error al inicializar la base de datos"
    exit 1
fi

cd ..
