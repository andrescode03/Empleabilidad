#!/bin/bash

echo "=========================================="
echo "   Solucionando permisos de Docker"
echo "=========================================="
echo ""

# Verificar si el usuario ya está en el grupo docker
if groups $USER | grep -q '\bdocker\b'; then
    echo "✓ El usuario ya está en el grupo docker"
else
    echo "Agregando usuario al grupo docker..."
    sudo usermod -aG docker $USER
    echo "✓ Usuario agregado al grupo docker"
    echo ""
    echo "IMPORTANTE: Debes ejecutar uno de estos comandos:"
    echo "  1. newgrp docker    (aplicar cambios en esta sesión)"
    echo "  2. Reiniciar sesión (cerrar y volver a abrir terminal)"
    echo ""
fi

echo "Verificando instalación de Docker..."
docker --version || { echo "ERROR: Docker no está instalado"; exit 1; }
docker compose version || { echo "ERROR: Docker Compose no está instalado"; exit 1; }

echo ""
echo "✓ Todo listo. Ahora ejecuta: ./run.sh"
