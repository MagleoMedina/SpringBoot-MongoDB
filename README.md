# Spring Boot + MongoDB — API de usuarios

API REST de ejemplo que conecta Spring Boot con MongoDB para listar y crear usuarios. Sirve como práctica de persistencia con Spring Data MongoDB, validación y separación en capas.

## Stack

- Java 21
- Spring Boot 3.5.6
- Spring Data MongoDB
- Jakarta Bean Validation
- Lombok
- Maven (wrapper incluido)

## API

El servidor escucha en el puerto **8081**.

| Método | Ruta | Descripción |
| --- | --- | --- |
| `GET` | `/api` | Lista todos los usuarios |
| `POST` | `/api` | Crea un usuario |

Cuerpo de ejemplo:

```json
{
  "name": "Magleo Medina",
  "email": "correo@ejemplo.com",
  "address": "Puerto Ordaz"
}
```

`UserEntity` se guarda en la colección `users` y valida `name`, `email` (`@Email`) y `address` con `@NotBlank`.

## Estructura

```
src/main/java/com/magleo/mongodb/
  MongoDbSpringBootApplication.java
  controllers/UserController.java
  models/UserEntity.java
  repository/UserRepository.java
  services/IUserService.java
  services/UserServiceImpl.java
src/main/resources/application.yml   # puerto y conexión a MongoDB
```

## Requisitos

- JDK 21
- MongoDB 7 o superior escuchando en `localhost:27017`

## Ejecución

```bash
# 1. arranca MongoDB (servicio local o contenedor)
docker run -d -p 27017:27017 --name mongo mongo:7

# 2. arranca la API
./mvnw spring-boot:run          # Linux / macOS
mvnw.cmd spring-boot:run        # Windows
```

La base configurada es `testdb` (`application.yml`).

## Notas

- No hay autenticación ni paginación: es una demo de capas.
- El `POST` devuelve `201` con el usuario guardado y `500` con el mensaje de error si falla la escritura.
- Los errores se devuelven como texto plano, sin un formato de error unificado.
