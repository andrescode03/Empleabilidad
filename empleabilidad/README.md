# Sistema de Gestión de Proyectos y Tareas

Sistema web para la gestión de proyectos y tareas con autenticación JWT, desarrollado con arquitectura hexagonal (Clean Architecture).

## 📋 Tabla de Contenidos

- [Descripción](#descripción)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Configuración](#instalación-y-configuración)
- [Cómo Ejecutar](#cómo-ejecutar)
- [Acceso a la Aplicación](#acceso-a-la-aplicación)
- [API Endpoints](#api-endpoints)
- [Ejemplos de Uso](#ejemplos-de-uso)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Reglas de Negocio](#reglas-de-negocio)
- [Comandos Útiles](#comandos-útiles)
- [Solución de Problemas](#solución-de-problemas)

---

## 📖 Descripción

Sistema que permite a los usuarios:
- Registrarse y autenticarse con JWT
- Crear y gestionar proyectos
- Crear y gestionar tareas dentro de los proyectos
- Activar proyectos (con validaciones de reglas de negocio)
- Completar tareas

**Características principales:**
- Autenticación JWT stateless (sin sesiones)
- Arquitectura hexagonal (Domain, Application, Infrastructure)
- Soft delete en entidades
- API REST documentada con Swagger/OpenAPI
- Frontend SPA integrado
- Containerización con Docker

---

## 🛠 Tecnologías

### Backend
- **Java 17**
- **Spring Boot 3.2.0**
  - Spring Data JPA
  - Spring Security
  - Spring Web
- **PostgreSQL 15**
- **JWT (jjwt 0.11.5)**
- **Lombok**
- **SpringDoc OpenAPI 2.3.0** (Swagger)

### Frontend
- HTML5
- JavaScript (Vanilla)
- CSS3

### DevOps
- **Docker**
- **Docker Compose**
- Maven (dentro del contenedor)

---

## ✅ Requisitos Previos

### Software Necesario

- **Docker** (v20.10 o superior)
- **Docker Compose** (v2.0 o superior)

**Verificar instalación:**
```bash
docker --version
docker compose version
```

### Configuración de Permisos Docker (Linux)

Si es la primera vez usando Docker, configura permisos:

```bash
# Agregar tu usuario al grupo docker
sudo usermod -aG docker $USER

# Aplicar cambios (elige una opción)
newgrp docker              # Opción 1: Aplicar en esta sesión
# o cierra y vuelve a abrir la terminal

# Verificar
docker ps
```

**Script automático incluido:**
```bash
./fix-docker-permissions.sh
```

---

## 🚀 Instalación y Configuración

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd empleabilidad
```

### 2. Verificar puertos disponibles

El proyecto usa estos puertos (asegúrate que estén libres):

| Servicio | Puerto |
|----------|--------|
| Aplicación Spring Boot | 8081 |
| PostgreSQL | 5433 |

**Verificar puertos en uso:**
```bash
sudo netstat -tulpn | grep -E '8081|5433'
# o
sudo ss -tulpn | grep -E '8081|5433'
```

Si están ocupados, puedes cambiarlos en `docker-compose.yml`.

### 3. Configuración de Variables de Entorno (Opcional)

El proyecto usa configuración por defecto, pero puedes personalizarla creando un archivo `.env`:

```bash
# .env (opcional)
POSTGRES_DB=projectmanagement
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
JWT_SECRET_KEY=tu-clave-secreta-aqui
JWT_EXPIRATION=86400000
```

---

## ▶️ Cómo Ejecutar

### Opción 1: Script de Inicio Rápido

```bash
./run.sh
```

### Opción 2: Comandos Docker Compose

```bash
# Construir e iniciar todos los servicios
docker compose up -d --build

# Ver logs en tiempo real
docker compose logs -f

# Ver estado de contenedores
docker compose ps
```

**Tiempo de inicio:** ~30 segundos (primera vez puede tardar 2-3 minutos descargando imágenes)

### Verificar que todo está corriendo

```bash
docker compose ps
```

Deberías ver:
```
NAME                    STATUS              PORTS
empleabilidad-app-1     Up                  0.0.0.0:8081->8080/tcp
empleabilidad-db-1      Up                  0.0.0.0:5433->5432/tcp
```

---

## 🌐 Acceso a la Aplicación

Una vez iniciado el proyecto, accede a:

| Servicio | URL | Descripción |
|----------|-----|-------------|
| **Frontend** | http://localhost:8081/index.html | Interfaz de usuario web |
| **Swagger UI** | http://localhost:8081/swagger-ui/index.html | Documentación interactiva de la API |
| **API Docs (JSON)** | http://localhost:8081/v3/api-docs | Especificación OpenAPI |

### Credenciales de Prueba

Durante el despliegue se creó un usuario de prueba:

```
Username: testuser
Password: password123
```

**O registra uno nuevo** usando el endpoint `/api/auth/register`.

---

## 📡 API Endpoints

### Autenticación (Públicos)

| Método | Endpoint | Descripción | Body |
|--------|----------|-------------|------|
| POST | `/api/auth/register` | Registrar nuevo usuario | `{"username":"user","email":"user@email.com","password":"pass"}` |
| POST | `/api/auth/login` | Iniciar sesión | `{"username":"user","password":"pass"}` |

### Proyectos (Requieren JWT)

| Método | Endpoint | Descripción | Body |
|--------|----------|-------------|------|
| POST | `/api/projects` | Crear proyecto | `{"name":"Nombre del Proyecto"}` |
| GET | `/api/projects` | Listar proyectos del usuario | - |
| PATCH | `/api/projects/{id}/activate` | Activar proyecto | - |

### Tareas (Requieren JWT)

| Método | Endpoint | Descripción | Body |
|--------|----------|-------------|------|
| POST | `/api/projects/{projectId}/tasks` | Crear tarea | `{"title":"Título de la tarea"}` |
| GET | `/api/projects/{projectId}/tasks` | Listar tareas del proyecto | - |
| PATCH | `/api/tasks/{id}/complete` | Completar tarea | - |

---

## 💡 Ejemplos de Uso

### 1. Registro de Usuario

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john@example.com",
    "password": "securePass123"
  }'
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 2. Login

```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "securePass123"
  }'
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 3. Crear Proyecto (con token)

```bash
TOKEN="tu-token-aqui"

curl -X POST http://localhost:8081/api/projects \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "name": "Proyecto Web"
  }'
```

**Respuesta:**
```json
{
  "id": "uuid-del-proyecto",
  "ownerId": "uuid-del-usuario",
  "name": "Proyecto Web",
  "status": "DRAFT"
}
```

### 4. Crear Tarea

```bash
PROJECT_ID="uuid-del-proyecto"
TOKEN="tu-token-aqui"

curl -X POST http://localhost:8081/api/projects/$PROJECT_ID/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "title": "Implementar login"
  }'
```

### 5. Completar Tarea

```bash
TASK_ID="uuid-de-la-tarea"
TOKEN="tu-token-aqui"

curl -X PATCH http://localhost:8081/api/tasks/$TASK_ID/complete \
  -H "Authorization: Bearer $TOKEN"
```

### 6. Activar Proyecto

```bash
PROJECT_ID="uuid-del-proyecto"
TOKEN="tu-token-aqui"

curl -X PATCH http://localhost:8081/api/projects/$PROJECT_ID/activate \
  -H "Authorization: Bearer $TOKEN"
```

---

## 📁 Estructura del Proyecto

```
empleabilidad/
├── src/
│   ├── main/
│   │   ├── java/com/example/projectmanagement/
│   │   │   ├── domain/                    # Entidades y reglas de negocio
│   │   │   │   ├── User.java
│   │   │   │   ├── Project.java
│   │   │   │   ├── Task.java
│   │   │   │   ├── ProjectStatus.java
│   │   │   │   └── exceptions/
│   │   │   ├── application/               # Casos de uso / Servicios
│   │   │   │   ├── CreateProjectService.java
│   │   │   │   ├── ActivateProjectService.java
│   │   │   │   ├── CreateTaskService.java
│   │   │   │   ├── CompleteTaskService.java
│   │   │   │   └── AuthenticationService.java
│   │   │   ├── ports/                     # Interfaces (inbound/outbound)
│   │   │   │   ├── inbound/               # Use cases
│   │   │   │   └── outbound/              # Repositories, adapters
│   │   │   ├── adapters/                  # Implementaciones
│   │   │   │   ├── rest/                  # Controllers REST
│   │   │   │   │   ├── AuthController.java
│   │   │   │   │   ├── ProjectController.java
│   │   │   │   │   ├── TaskController.java
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   └── dto/               # DTOs
│   │   │   │   └── persistence/           # JPA adapters
│   │   │   │       ├── ProjectPersistenceAdapter.java
│   │   │   │       ├── TaskPersistenceAdapter.java
│   │   │   │       └── repositories/      # JPA Repositories
│   │   │   └── infrastructure/            # Configuración
│   │   │       ├── config/
│   │   │       │   ├── SecurityConfig.java
│   │   │       │   └── OpenApiConfig.java
│   │   │       └── security/
│   │   │           ├── JwtService.java
│   │   │           ├── JwtAuthenticationFilter.java
│   │   │           ├── CustomUserDetailsService.java
│   │   │           └── SecurityAdapter.java
│   │   └── resources/
│   │       ├── application.properties     # Configuración Spring Boot
│   │       └── static/
│   │           └── index.html             # Frontend SPA
│   └── test/                              # Tests unitarios
├── pom.xml                                # Dependencias Maven
├── Dockerfile                             # Build multi-stage
├── docker-compose.yml                     # Orquestación de servicios
├── run.sh                                 # Script de inicio
├── fix-docker-permissions.sh              # Script configuración Docker
├── README.md                              # Este archivo
├── DEPLOYMENT_REPORT.md                   # Reporte de despliegue
├── PRE_EXECUTION_CHECKLIST.md            # Checklist pre-ejecución
└── PROJECT_CONTEXT.md                     # Contexto del proyecto
```

---

## 🎯 Reglas de Negocio

### Proyectos

1. **Estados de Proyecto:**
   - `DRAFT` - Estado inicial al crear un proyecto
   - `ACTIVE` - Proyecto activado y en uso

2. **Activación de Proyectos:**
   - ❌ Un proyecto NO puede activarse si no tiene al menos **una tarea activa** (no completada)
   - ✅ Debe tener mínimo 1 tarea pendiente (`completed: false`)

3. **Soft Delete:**
   - Los proyectos eliminados se marcan con `deleted: true`
   - No se eliminan físicamente de la base de datos

### Tareas

1. **Estados de Tarea:**
   - `completed: false` - Tarea pendiente (estado inicial)
   - `completed: true` - Tarea completada

2. **Completar Tareas:**
   - ✅ Una tarea puede completarse con el endpoint `PATCH /api/tasks/{id}/complete`
   - ❌ Una tarea completada NO puede volver a estado pendiente (irreversible)

### Autenticación

1. **JWT Tokens:**
   - Expiración: 24 horas (86400000 ms)
   - Algoritmo: HS256
   - Stateless (sin sesiones en servidor)

2. **Passwords:**
   - Encriptados con BCrypt
   - Nunca se retornan en las respuestas

---

## 🔧 Comandos Útiles

### Gestión de Contenedores

```bash
# Iniciar servicios
docker compose up -d

# Iniciar con rebuild
docker compose up -d --build

# Detener servicios
docker compose down

# Detener y eliminar volúmenes (⚠️ borra datos)
docker compose down -v

# Ver logs en tiempo real
docker compose logs -f

# Ver logs solo de la app
docker compose logs -f app

# Ver estado
docker compose ps

# Reiniciar un servicio
docker compose restart app
```

### Acceso a Contenedores

```bash
# Acceder al contenedor de la aplicación
docker compose exec app sh

# Acceder a PostgreSQL
docker compose exec db psql -U postgres -d projectmanagement

# Ver usuarios en la base de datos
docker compose exec db psql -U postgres -d projectmanagement \
  -c "SELECT id, username, email FROM users;"
```

### Desarrollo

```bash
# Ver logs de errores
docker compose logs app | grep -i error

# Seguir logs de Spring Boot
docker compose logs -f app | grep -E "INFO|ERROR|WARN"

# Reconstruir solo la app (más rápido)
docker compose up -d --build --no-deps app
```

---

## 🐛 Solución de Problemas

### Error: "Permission denied" al ejecutar Docker

**Problema:**
```
permission denied while trying to connect to the Docker daemon socket
```

**Solución:**
```bash
# Agregar usuario al grupo docker
sudo usermod -aG docker $USER
newgrp docker

# O usar el script incluido
./fix-docker-permissions.sh
```

---

### Error: "Port is already allocated"

**Problema:**
```
Bind for 0.0.0.0:8081 failed: port is already allocated
```

**Solución:**
```bash
# Opción 1: Detener el proceso que usa el puerto
sudo lsof -i :8081
sudo kill -9 <PID>

# Opción 2: Cambiar el puerto en docker-compose.yml
# Edita la línea:
ports:
  - "8082:8080"  # Cambia 8081 por 8082
```

---

### Error 500 al hacer Login/Register

**Problema:** API retorna error 500

**Solución:**
```bash
# 1. Ver logs para identificar el error
docker compose logs app --tail 100

# 2. Verificar que la base de datos esté corriendo
docker compose ps

# 3. Reiniciar servicios
docker compose restart

# 4. Si persiste, limpiar y reiniciar todo
docker compose down -v
docker compose up -d --build
```

---

### Frontend retorna 403 Forbidden

**Problema:** Al acceder a http://localhost:8081/index.html retorna 403

**Solución:**
```bash
# Verificar que SecurityConfig permite acceso a recursos estáticos
# El archivo debe incluir en requestMatchers:
# "/", "/index.html", "/*.html", "/*.css", "/*.js", "/*.ico"

# Reconstruir la aplicación
docker compose up -d --build
```

---

### Swagger no carga

**Problema:** Swagger UI no funciona o muestra errores

**Solución:**
```bash
# Usar la URL correcta:
http://localhost:8081/swagger-ui/index.html

# NO usar (obsoleto):
http://localhost:8081/swagger-ui.html
```

---

### Base de datos no inicia

**Problema:** Contenedor de PostgreSQL no arranca

**Solución:**
```bash
# Ver logs del contenedor
docker compose logs db

# Verificar permisos del volumen
ls -la

# Eliminar volumen y reiniciar (⚠️ borra datos)
docker compose down -v
docker compose up -d
```

---

## 📚 Documentación Adicional

- **DEPLOYMENT_REPORT.md** - Reporte detallado del despliegue y correcciones realizadas
- **PRE_EXECUTION_CHECKLIST.md** - Checklist completo de verificación antes de ejecutar proyectos
- **PROJECT_CONTEXT.md** - Contexto y decisiones arquitectónicas del proyecto

---

## 🤝 Contribuir

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

---

## 📝 Licencia

Este proyecto es de uso educativo.

---

## 👥 Contacto

Para preguntas o soporte, contacta al equipo de desarrollo.

---

**Última actualización:** 2026-01-05
