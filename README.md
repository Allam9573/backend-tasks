# API Rest para una app de notas

### Herramientas utilizadas

* [Spring Boot v4.2.0](https://spring.io/projects/spring-boot)
* [MySQL Server v.8.0.46](https://dev.mysql.com/downloads/installer/)
* [Spring Boot DevTools](https://docs.spring.io/spring-boot/4.2.0/reference/using/devtools.html)
* [Spring Web](https://docs.spring.io/spring-boot/4.2.0/reference/web/servlet.html)
* [Spring Data JPA](https://docs.spring.io/spring-boot/4.2.0/reference/data/sql.html#data.sql.jpa-and-spring-data)


### La finalidad del presente proyecto sera exponer una api para la gestion de notas, y poder ser consumida por un cliente (ej: Frontend en React, aplicacion en React Native, entre otros).

## Endpoints - Notas

| Método | Ruta | Descripción | Respuesta |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/tasks` | Crea una nueva nota | `201 Created` |
| `GET` | `/api/v1/tasks` | Lista todas las notas | `200 OK` |
| `PUT` | `/api/v1/tasks/{id}` | Actualiza el contenido de una nota | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/v1/tasks/{id}` | Elimina la nota | `200 OK` / `404 Not Found` |

### Crear nueva nota (`POST /api/v1/tasks`)

**Request Body:**
```json
{
  "title": "Crear diagrama",
  "description":"Hacer diagrama de BD",
}