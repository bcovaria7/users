# User API

API RESTful para la **creación y gestión de usuarios**, desarrollada con
**Spring Boot 3**, **Java 17**, **H2 Database** y **JWT** para
autenticación.

## 🚀 Características

-   Registro de usuarios con validaciones.
-   Autenticación mediante JWT.
-   Endpoints que aceptan y devuelven solo **JSON**.
-   Manejo centralizado de errores con formato estándar: { "mensaje":
    "detalle del error" }
-   Persistencia en **H2 en memoria**.
-   Documentación interactiva con **Swagger UI**.
-   Pruebas unitarias con **JUnit 5** y **Spring Boot Test**.

## 🛠️ Tecnologías usadas

-   Java 17\
-   Spring Boot 3.3.5\
-   Spring Web / Spring Data JPA / Spring Security\
-   H2 Database\
-   JWT (jjwt 0.11.5)\
-   Lombok\
-   Swagger (springdoc-openapi 2.5.0)\
-   JUnit 5, MockMvc, Spring Security Test

## 📦 Instalación y ejecución

### 1. Clonar el repositorio

``` bash
git clone https://github.com/tu-usuario/user-api.git
cd user-api
```

### 2. Compilar y ejecutar

``` bash
./mvnw spring-boot:run
```

La aplicación quedará corriendo en:\
👉 http://localhost:8080

## 🔑 Endpoints principales

### Registro de usuario

**POST** `/api/users`

Body:

``` json
{
  "name": "Juana Pérez",
  "email": "juana@example.com",
  "password": "Password123",
  "phones": [
    { "number": "1234567", "citycode": "1", "contrycode": "57" }
  ]
}
```

Respuesta (201 Created):

``` json
{
  "id": "d290f1ee-6c54-4b01-90e6-d701748f0851",
  "created": "2025-08-28T18:30:00Z",
  "modified": "2025-08-28T18:30:00Z",
  "lastLogin": "2025-08-28T18:30:00Z",
  "token": "jwt_token_generado",
  "isActive": true
}
```

## 📄 Documentación Swagger

Disponible en:\
👉 http://localhost:8080/swagger-ui.html

## Diagramas
Arquitectura
![Diagrama Arquitectura](diagrams/Arquitectura.png)
Clases
![UML Clases](diagrams/clases.png)


## 🧪 Pruebas

Ejecutar todos los tests con:

``` bash
./mvnw test
```

Incluye pruebas para: - Creación de usuario exitosa. - Creación con
email duplicado. - Validaciones de formato. - Autenticación con JWT.

## 👤 Autor

Desarrollado por **Brayan Covaría** ✨
