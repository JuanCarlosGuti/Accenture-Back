# 🏪 Franchise API

API REST reactiva para gestión de franquicias, sucursales y productos, desarrollada como prueba técnica para Accenture.

## 📋 Tabla de Contenidos

- [Descripción](#-descripción)
- [Tecnologías](#-tecnologías)
- [Arquitectura](#-arquitectura)
- [Requisitos Previos](#-requisitos-previos)
- [Ejecución Local](#-ejecución-local)
- [Ejecución con Docker](#-ejecución-con-docker)
- [Endpoints de la API](#-endpoints-de-la-api)
- [Testing](#-testing)
- [Despliegue en AWS](#-despliegue-en-aws)
- [Estructura del Proyecto](#-estructura-del-proyecto)

## 📝 Descripción

Sistema para administrar franquicias con las siguientes características:

- **Franquicia**: Compuesta por un nombre y una lista de sucursales
- **Sucursal**: Compuesta por un nombre y un listado de productos
- **Producto**: Compuesto por un nombre y una cantidad de stock

### Funcionalidades

| Criterio | Implementado |
|----------|:------------:|
| Agregar nueva franquicia | ✅ |
| Agregar sucursal a franquicia | ✅ |
| Agregar producto a sucursal | ✅ |
| Eliminar producto de sucursal | ✅ |
| Modificar stock de producto | ✅ |
| Producto con más stock por sucursal | ✅ |
| Actualizar nombre de franquicia | ✅ |
| Actualizar nombre de sucursal | ✅ |
| Actualizar nombre de producto | ✅ |

## 🛠 Tecnologías

| Categoría | Tecnología |
|-----------|------------|
| **Lenguaje** | Java 17 |
| **Framework** | Spring Boot 3.2.1 |
| **Programación Reactiva** | Spring WebFlux + Project Reactor |
| **Base de Datos** | MongoDB (Reactiva) |
| **Documentación API** | OpenAPI 3.0 / Swagger UI |
| **Testing** | JUnit 5, Mockito, Reactor Test |
| **Contenerización** | Docker + Docker Compose |
| **IaC** | Terraform (AWS) |
| **Build Tool** | Maven |

## 🏗 Arquitectura

El proyecto sigue los principios de **Clean Architecture** con las siguientes capas:

```
┌─────────────────────────────────────────────────────────────┐
│                    Infrastructure Layer                      │
│  ┌─────────────────┐  ┌─────────────────┐  ┌──────────────┐ │
│  │   REST API      │  │   Persistence   │  │   Config     │ │
│  │  (Controllers)  │  │   (MongoDB)     │  │              │ │
│  └────────┬────────┘  └────────┬────────┘  └──────────────┘ │
│           │                    │                             │
├───────────┼────────────────────┼─────────────────────────────┤
│           ▼                    ▼                             │
│  ┌─────────────────────────────────────────────────────────┐ │
│  │                   Application Layer                      │ │
│  │                     (Use Cases)                          │ │
│  └───────────────────────────┬─────────────────────────────┘ │
│                              │                               │
├──────────────────────────────┼───────────────────────────────┤
│                              ▼                               │
│  ┌─────────────────────────────────────────────────────────┐ │
│  │                    Domain Layer                          │ │
│  │            (Entities, Ports, Exceptions)                 │ │
│  └─────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

### Estructura de Paquetes

```
com.accenture.franchise
├── domain                    # Capa de dominio (núcleo)
│   ├── model                 # Entidades de dominio
│   ├── port                  # Interfaces (puertos)
│   │   ├── in                # Puertos de entrada (casos de uso)
│   │   └── out               # Puertos de salida (repositorios)
│   └── exception             # Excepciones de dominio
├── application               # Capa de aplicación
│   └── usecase               # Implementación de casos de uso
└── infrastructure            # Capa de infraestructura
    ├── persistence           # Adaptadores de persistencia
    │   ├── entity            # Entidades de MongoDB
    │   ├── repository        # Repositorios reactivos
    │   ├── mapper            # Mappers entidad-dominio
    │   └── adapter           # Implementación de puertos
    └── rest                  # Adaptadores REST
        ├── controller        # Controladores reactivos
        ├── dto               # DTOs de request/response
        └── exception         # Manejo global de errores
```

## 📦 Requisitos Previos

- **Java 17** o superior
- **Maven 3.8+**
- **Docker** y **Docker Compose** (para ejecución containerizada)
- **MongoDB** (para ejecución local sin Docker)

## 🚀 Ejecución Local

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd franchise-api
```

### 2. Opción A: Con MongoDB local

Asegúrate de tener MongoDB ejecutándose en `localhost:27017`:

```bash
./mvnw spring-boot:run
```

### 3. Opción B: Solo MongoDB en Docker

```bash
# Iniciar MongoDB en Docker
docker run -d --name mongodb -p 27017:27017 mongo:7.0

# Ejecutar la aplicación
./mvnw spring-boot:run
```

La API estará disponible en: `http://localhost:8080`

## 🐳 Ejecución con Docker

### Usando Docker Compose (Recomendado)

```bash
# Construir e iniciar todos los servicios
docker-compose up --build

# O en modo detached
docker-compose up --build -d
```

### Verificar los servicios

```bash
# Ver logs
docker-compose logs -f franchise-api

# Verificar estado
docker-compose ps
```

### Detener servicios

```bash
docker-compose down

# Eliminar también los volúmenes
docker-compose down -v
```

### URLs Disponibles

| Servicio | URL |
|----------|-----|
| **API** | http://localhost:8080/api/franchises |
| **Swagger UI** | http://localhost:8080/swagger-ui.html |
| **OpenAPI JSON** | http://localhost:8080/api-docs |

## 📡 Endpoints de la API

### Franquicias

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/franchises` | Crear nueva franquicia |
| `GET` | `/api/franchises` | Listar todas las franquicias |
| `GET` | `/api/franchises/{id}` | Obtener franquicia por ID |
| `PATCH` | `/api/franchises/{id}/name` | Actualizar nombre de franquicia |

### Sucursales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/franchises/{franchiseId}/branches` | Agregar sucursal |
| `PATCH` | `/api/franchises/{franchiseId}/branches/{branchId}/name` | Actualizar nombre |

### Productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/franchises/{fid}/branches/{bid}/products` | Agregar producto |
| `DELETE` | `/api/franchises/{fid}/branches/{bid}/products/{pid}` | Eliminar producto |
| `PATCH` | `/api/franchises/{fid}/branches/{bid}/products/{pid}/stock` | Modificar stock |
| `PATCH` | `/api/franchises/{fid}/branches/{bid}/products/{pid}/name` | Actualizar nombre |

### Consultas Especiales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/franchises/{id}/top-stock-products` | Producto con más stock por sucursal |

### Ejemplos de Uso (cURL)

```bash
# Crear franquicia
curl -X POST http://localhost:8080/api/franchises \
  -H "Content-Type: application/json" \
  -d '{"name": "Mi Franquicia"}'

# Agregar sucursal
curl -X POST http://localhost:8080/api/franchises/{franchiseId}/branches \
  -H "Content-Type: application/json" \
  -d '{"name": "Sucursal Centro"}'

# Agregar producto
curl -X POST http://localhost:8080/api/franchises/{fid}/branches/{bid}/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Producto A", "stock": 100}'

# Modificar stock
curl -X PATCH http://localhost:8080/api/franchises/{fid}/branches/{bid}/products/{pid}/stock \
  -H "Content-Type: application/json" \
  -d '{"stock": 150}'

# Obtener productos con más stock
curl http://localhost:8080/api/franchises/{franchiseId}/top-stock-products
```

## 🧪 Testing

### Ejecutar todas las pruebas

```bash
./mvnw test
```

### Ejecutar pruebas con cobertura

```bash
./mvnw test jacoco:report
```

### Tipos de pruebas implementadas

- **Unit Tests**: Pruebas de casos de uso (`FranchiseUseCaseTest`)
- **Controller Tests**: Pruebas de endpoints (`FranchiseControllerTest`)
- **Domain Tests**: Pruebas de entidades de dominio (`DomainModelTest`)

## ☁️ Despliegue en AWS

El proyecto incluye configuración de **Terraform** para desplegar en AWS con:

- **VPC** con subnets públicas y privadas
- **ECS Fargate** para ejecutar la aplicación
- **DocumentDB** (compatible con MongoDB)
- **Application Load Balancer**
- **ECR** para almacenar imágenes Docker

### Pasos para desplegar

```bash
cd terraform

# Inicializar Terraform
terraform init

# Configurar variables
cp terraform.tfvars.example terraform.tfvars
# Editar terraform.tfvars con tus valores

# Revisar el plan
terraform plan

# Aplicar infraestructura
terraform apply
```

### Subir imagen a ECR

```bash
# Login a ECR
aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin <account-id>.dkr.ecr.us-east-1.amazonaws.com

# Construir y etiquetar
docker build -t franchise-api .
docker tag franchise-api:latest <ecr-repository-url>:latest

# Subir imagen
docker push <ecr-repository-url>:latest
```

## 📁 Estructura del Proyecto

```
franchise-api/
├── src/
│   ├── main/
│   │   ├── java/com/accenture/franchise/
│   │   │   ├── FranchiseApiApplication.java
│   │   │   ├── domain/
│   │   │   ├── application/
│   │   │   └── infrastructure/
│   │   └── resources/
│   │       ├── application.yml
│   │       └── application-docker.yml
│   └── test/
│       └── java/com/accenture/franchise/
├── terraform/
│   ├── main.tf
│   ├── variables.tf
│   ├── vpc.tf
│   ├── security_groups.tf
│   ├── documentdb.tf
│   ├── ecs.tf
│   ├── alb.tf
│   └── outputs.tf
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

## 👤 Autor

Desarrollado como prueba técnica para **Accenture**

---

## 📄 Licencia

Este proyecto es parte de una prueba técnica y su uso está restringido a fines de evaluación.
