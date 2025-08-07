#!/bin/bash

# Script para levantar los servicios de Aerolínea
# Detecta automáticamente la IP y permite configurar puertos

echo "🚀 Iniciando servicios de Aerolínea"
echo "=================================="

# Función para detectar la IP local
get_local_ip() {
    # En macOS, obtenemos la IP de la interfaz en0 (Ethernet/WiFi)
    local_ip=$(ifconfig en0 | grep "inet " | awk '{print $2}')
    
    # Si no encontramos en en0, buscamos en otras interfaces
    if [ -z "$local_ip" ]; then
        local_ip=$(ifconfig | grep "inet " | grep -v 127.0.0.1 | awk '{print $2}' | head -1)
    fi
    
    # Si aún no encontramos, usamos localhost
    if [ -z "$local_ip" ]; then
        local_ip="127.0.0.1"
    fi
    
    echo $local_ip
}

# Detectar IP automáticamente
DETECTED_IP=$(get_local_ip)
echo "📍 IP detectada: $DETECTED_IP"

# Configurar puertos
echo ""
echo "🔧 Configuración de puertos:"
read -p "Puerto para el backend (predeterminado: 8080): " BACKEND_PORT
BACKEND_PORT=${BACKEND_PORT:-8080}

read -p "Puerto para el frontend (predeterminado: 5173): " FRONTEND_PORT
FRONTEND_PORT=${FRONTEND_PORT:-5173}

echo ""
echo "📋 Resumen de configuración:"
echo "   Backend: http://$DETECTED_IP:$BACKEND_PORT"
echo "   Frontend: http://$DETECTED_IP:$FRONTEND_PORT"
echo ""

# Crear archivo de configuración temporal
CONFIG_FILE=".env.local"
echo "VITE_BACKEND_URL=http://$DETECTED_IP:$BACKEND_PORT" > $CONFIG_FILE
echo "VITE_FRONTEND_URL=http://$DETECTED_IP:$FRONTEND_PORT" >> $CONFIG_FILE

echo "✅ Archivo de configuración creado: $CONFIG_FILE"

# Función para limpiar al salir
cleanup() {
    echo ""
    echo "🛑 Deteniendo servicios..."
    # Matar procesos en segundo plano
    jobs -p | xargs -r kill
    rm -f $CONFIG_FILE
    echo "✅ Servicios detenidos"
    exit 0
}

# Capturar Ctrl+C
trap cleanup SIGINT

echo ""
echo "🚀 Iniciando servicios..."
echo ""

# Iniciar backend en segundo plano
echo "🔧 Iniciando backend en puerto $BACKEND_PORT..."
cd back
mvn exec:java -Dexec.mainClass="com.sources.app.App" -Dexec.args="$BACKEND_PORT" &
BACKEND_PID=$!
cd ..

# Esperar un poco para que el backend se inicie
sleep 5

# Iniciar frontend en segundo plano
echo "🎨 Iniciando frontend en puerto $FRONTEND_PORT..."
cd front/Aerolinea
# Usar configuración más compatible para Vite
VITE_BACKEND_URL="http://$DETECTED_IP:$BACKEND_PORT" npm run dev -- --host 0.0.0.0 --port $FRONTEND_PORT &
FRONTEND_PID=$!
cd ../..

echo ""
echo "✅ Servicios iniciados correctamente!"
echo ""
echo "🌐 URLs de acceso:"
echo "   Backend API: http://$DETECTED_IP:$BACKEND_PORT"
echo "   Frontend: http://$DETECTED_IP:$FRONTEND_PORT"
echo ""
echo "📝 Endpoints disponibles:"
echo "   - http://$DETECTED_IP:$BACKEND_PORT/api/test (Prueba de conexión)"
echo "   - http://$DETECTED_IP:$BACKEND_PORT/api/flights (Datos de vuelos)"
echo "   - http://$DETECTED_IP:$BACKEND_PORT/api/users (Datos de usuarios)"
echo ""
echo "⏹️  Presiona Ctrl+C para detener todos los servicios"
echo ""

# Mantener el script ejecutándose
wait
