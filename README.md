# ForoHub Backend

API REST desarrollada con **Spring Boot** que replica el funcionamiento del backend de un foro de discusión.  
La aplicación permite crear, listar, actualizar y eliminar tópicos, además de implementar autenticación y autorización utilizando **JWT (JSON Web Token)**.

Este proyecto fue desarrollado como parte del challenge **ForoHub** de Alura.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- Hibernate
- MySQL
- Flyway
- Maven

---

## Características principales

La API permite:

- Autenticación de usuarios mediante JWT
- Crear nuevos tópicos
- Listar tópicos con paginación
- Consultar un tópico específico
- Actualizar tópicos existentes
- Eliminar tópicos
- Validación de datos en las solicitudes
- Manejo global de errores
- Migraciones automáticas de base de datos con Flyway
- Protección de endpoints mediante Spring Security

---

## Estructura del proyecto

```
src/main/java/com/forohub

config
    SecurityConfig

controller
    TopicoController
    AutenticacionController

domain
    topico
    usuario

dto
    DatosRegistroTopico
    DatosListadoTopico
    DatosAutenticacionUsuario

infra
    security
    errores

repository
    TopicoRepository
    UsuarioRepository

service
    AutenticacionService
    TokenService
```

---

## Configuración de la base de datos

Crear una base de datos en MySQL:

```sql
CREATE DATABASE forohub;
```

Configurar el archivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=root
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration

api.security.secret=12345678912345678912345678912345
```

Flyway ejecutará automáticamente las migraciones para crear las tablas necesarias.

---

## Autenticación

La autenticación se realiza mediante **JWT (JSON Web Token)**.

### Endpoint de login

```
POST /login
```

Body:

```json
{
  "login": "admin",
  "clave": "123456"
}
```

Respuesta esperada:

```json
{
  "token": "jwt_token_generado"
}
```

El token debe enviarse en los siguientes endpoints usando el header:

```
Authorization: Bearer jwt_token_generado
```

---

## Endpoints principales

### Listar tópicos

```
GET /topicos
```

---

### Crear tópico

```
POST /topicos
```

Body:

```json
{
  "titulo": "Nuevo tópico",
  "mensaje": "Contenido del tópico",
  "autor": "Autor",
  "curso": "Spring Boot"
}
```

---

### Obtener un tópico

```
GET /topicos/{id}
```

---

### Actualizar tópico

```
PUT /topicos/{id}
```

---

### Eliminar tópico

```
DELETE /topicos/{id}
```

---

## Paginación

La lista de tópicos soporta paginación utilizando parámetros:

```
GET /topicos?page=0&size=10&sort=fechaCreacion
```

---

## Cómo ejecutar el proyecto

Clonar el repositorio:

```bash
git clone https://github.com/lauv108/forohub-backend.git
```

Entrar en la carpeta del proyecto:

```bash
cd forohub-backend
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

La API estará disponible en:

```
http://localhost:8080
```

---

## Autor

Proyecto desarrollado por **Laura Velásquez** como parte del challenge **ForoHub Backend**.
