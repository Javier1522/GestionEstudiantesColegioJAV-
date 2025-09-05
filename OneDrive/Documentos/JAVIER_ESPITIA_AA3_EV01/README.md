# Gestión de Estudiantes — Módulo (AA3-EV01)

Este proyecto implementa un módulo **Stand Alone (API web) con JAX‑RS (Jersey 3)** sobre **Jakarta EE** desplegable en **Tomcat 11**, cumpliendo los lineamientos:

- Uso de **framework** visto en el componente (JAX‑RS / Jersey).
- Arquitectura por capas (**DAO + Service + Resource**).
- **JDBC** con **HikariCP** y **MySQL**.
- Código comentado y cumpliendo estándares.
- Proyecto con **versionamiento Git**.
- **Colección Postman** para probar endpoints.

## Requisitos

- JDK 17+
- Maven 3.8+
- MySQL 8+
- Tomcat 11 (Servlet 6)
- Postman

## Configuración

1. Importar el proyecto como Maven.
2. Ajustar `src/main/resources/application.properties` (URL, usuario, contraseña).
3. Ejecutar `sql/schema.sql` en MySQL.
4. `mvn clean package` y desplegar el `WAR` en Tomcat 11.
5. La API quedará bajo `http://localhost:8080/gestion-estudiantes/api` (según contexto del WAR).

## Endpoints

- `GET    /api/alumnos` — Lista alumnos
- `GET    /api/alumnos/{id}` — Obtiene por id
- `POST   /api/alumnos` — Crea alumno (JSON)
- `PUT    /api/alumnos/{id}` — Actualiza
- `DELETE /api/alumnos/{id}` — Elimina
- `GET    /api/alumnos/salud` — Ping sencillo

### JSON de ejemplo (POST/PUT)
```json
{
  "nombre": "María",
  "apellido": "López",
  "correo": "maria.lopez@colegio.edu"
}
```

## Pruebas con Postman

Importe `postman/GestionEstudiantes.postman_collection.json`.
Incluye requests para todos los endpoints, con ejemplos de cuerpo y variables.

## Estándares seguidos (resumen)

- Convenciones de nombres Java (clases PascalCase, métodos/variables camelCase).
- Comentarios Javadoc en clases públicas y métodos relevantes.
- Separación de capas y SRP.
- Manejo de errores con DTO `ApiError` y códigos HTTP correctos.
- Validación con Jakarta Validation (`@Valid`, `@NotBlank`, `@Email`, etc.).
- Uso de conexión pool (HikariCP).

## Versionamiento (recomendado)

```bash
git init
git add .
git commit -m "AA3-EV01: módulo alumnos con JAX-RS + JDBC"
git remote add origin <URL-DE-SU-REPOSITORIO>
git branch -M main
git push -u origin main
```

**Nombre del ZIP sugerido:** `JAVIER_ESPITIA_AA3_EV01.zip`
