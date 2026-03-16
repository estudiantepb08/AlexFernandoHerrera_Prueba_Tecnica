# Poliza API

API REST para la gestión de pólizas de arrendamiento (individuales y colectivas).

## Tecnologías
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database

## Seguridad

Todos los endpoints requieren el header:

x-api-key: 123456

## Endpoints

GET /polizas?tipo=&estado=  
GET /polizas/{id}/riesgos  
POST /polizas/{id}/renovar  
POST /polizas/{id}/cancelar  
POST /polizas/{id}/riesgos  
POST /riesgos/{id}/cancelar  
POST /core-mock/evento
En el directorio postman se encuentra la collecion con los request creados

## Ejecutar el proyecto

mvn spring-boot:run

Servidor:

http://localhost:8080

## Arquitectura

Arquitectura basada en capas:

Controller → Service → Repository → Database

Componentes principales:

- Servicio de pólizas
- Servicio de riesgos
- Mock de integración CORE
- Base de datos H2

## Diagramas

Ver carpeta `/docs`
