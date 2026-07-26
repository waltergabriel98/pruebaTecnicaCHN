# Sistema Web de Gestión de Préstamos Bancarios - CHN

## Descripción

Sistema web que se desarrollo para gestionar clientes, solicitudes de préstamos, préstamos y pagos

## Tecnologías utilizadas

### Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- SQL Server Driver
- Lombok
- Maven

### Frontend

- Angular
- TypeScript
- HTML
- CSS

### Base de datos

- SQL Server

### Contenedores

- Docker
- Docker Compose

## Requisitos previos

Antes de ejecutar el proyecto, se debe tener instalado:

- Java JDK 21
- Node.js
- Angular CLI
- Docker Desktop
- SQL Server Management Studio
- Git

## Ejecución de la base de datos

Desde la carpeta principal del proyecto, ejecutar:

```bash
docker compose up -d
```

Luego conectarse desde SQL Server Management Studio con los siguientes datos:

```text
Servidor: localhost,1433
Usuario: sa
Contraseña: Chn2026.*
```


Después de conectarse a SQL Server, ejecutar el script de base de datos ubicado en:

```text
database/Scripts de base de datos.sql
```

## Ejecución del backend

Entrar a la carpeta del backend:

```bash
cd backend
```

Ejecutar la aplicación Spring Boot:

```bash
./mvnw spring-boot:run
```

El backend se ejecuta en:

```text
http://localhost:8080
```

## Configuración del backend

El archivo de configuración se encuentra en:

```text
backend/src/main/resources/application.properties
```

Configuración de ejemplo:

```properties
spring.application.name=prestamos

spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=chn_prestamos;encrypt=true;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=Chn2026.*
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServerDialect
spring.jpa.open-in-view=false

server.port=8080
```

## Ejecución del frontend

Entrar a la carpeta del frontend:

```bash
cd frontend
```

Instalar dependencias:

```bash
npm install
```

Ejecutar Angular:

```bash
ng serve
```

El frontend se ejecuta en:

```text
http://localhost:4200
```

## Endpoints principales

### Clientes

```http
GET    /api/clientes
GET    /api/clientes/{id}
POST   /api/clientes
PUT    /api/clientes/{id}
DELETE /api/clientes/{id}
```


### Solicitudes de préstamo

```http
GET    /api/solicitudes
GET    /api/solicitudes/{id}
GET    /api/solicitudes/cliente/{idCliente}
GET    /api/solicitudes/cliente/{idCliente}/pendientes
POST   /api/solicitudes
PUT    /api/solicitudes/{id}
PUT    /api/solicitudes/{id}/aprobar
PUT    /api/solicitudes/{id}/rechazar
DELETE /api/solicitudes/{id}
```

### Préstamos aprobados

```http
GET  /api/prestamos
GET  /api/prestamos/{id}
GET  /api/prestamos/cliente/{idCliente}
POST /api/prestamos
```


### Pagos

```http
POST /api/pagos
GET  /api/pagos/prestamo/{idPrestamo}
GET  /api/pagos/prestamo/{idPrestamo}/saldo
```


### Verificar clientes

```http
GET http://localhost:8080/api/clientes
```

### Crear solicitud

```http
POST http://localhost:8080/api/solicitudes
```

Body de ejemplo:

```json
{
  "idCliente": 1,
  "montoSolicitado": 25000.00,
  "plazoMeses": 36
}
```

### Aprobar solicitud

```http
PUT http://localhost:8080/api/solicitudes/1/aprobar
```

### Crear préstamo aprobado

```http
POST http://localhost:8080/api/prestamos
```

Body de ejemplo:

```json
{
  "idSolicitud": 1,
  "idCliente": 1,
  "montoAprobado": 10000.00,
  "plazoMeses": 24,
  "tasaInteres": 8.50,
  "estadoPago": "PENDIENTE"
}
```

### Registrar pago

```http
POST http://localhost:8080/api/pagos
```

Body de ejemplo:

```json
{
  "idPrestamo": 1,
  "montoPago": 1500.00,
  "metodoPago": "EFECTIVO"
}
```

### Consultar saldo pendiente

```http
GET http://localhost:8080/api/pagos/prestamo/1/saldo
```


## Comandos útiles de Docker

Levantar los servicios:

```bash
docker compose up -d
```

Ver contenedores activos:

```bash
docker ps
```


Detener servicios:

```bash
docker compose down
```

Detener servicios y eliminar volúmenes:

```bash
docker compose down -v
```

