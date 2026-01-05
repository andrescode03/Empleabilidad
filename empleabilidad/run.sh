#!/bin/bash
set -e

echo "=================================================="
echo "   Project Management System - Quick Start"
echo "=================================================="

# Check for Docker
if ! command -v docker &> /dev/null; then
    echo "Error: Docker could not be found. Please install Docker and Docker Compose."
    exit 1
fi

echo "[1/3] Building and Starting Containers..."
echo "      (This uses the multi-stage Dockerfile, so you don't need Maven installed)"

# Build and Run
docker compose up -d --build

echo ""
echo "[2/3] Waiting for services to be healthy..."
echo "      (Waiting 10 seconds for DB and App to initialize)"
sleep 10

echo ""
echo "[3/3] Ready!"
echo "--------------------------------------------------"
echo "Frontend: http://localhost:8080/index.html"
echo "Swagger:  http://localhost:8080/swagger-ui.html"
echo "--------------------------------------------------"
echo "Logs: docker compose logs -f"
echo "Stop: docker compose down"
