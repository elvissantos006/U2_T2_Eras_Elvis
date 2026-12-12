# API REST - Gestión de Matrículas Académicas (UTEQ)

Proyecto académico desarrollado en **Java 21** y **Spring Boot 4.1.3** para la gestión integral de matrículas universitarias mediante una arquitectura en capas, persistencia con **Spring Data JPA** sobre base de datos en memoria **H2**, validación de datos con **Jakarta Validation** y manejo global de excepciones.

---

## Tecnologías Utilizadas

* **Lenguaje:** Java 21
* **Framework:** Spring Boot 4.1.3 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `spring-boot-h2console`)
* **Base de datos:** H2 Database (en memoria: `jdbc:h2:mem:matriculasdb`)
* **Gestor de dependencias:** Apache Maven (`mvnw`)
* **Pruebas de API:** Postman

---

## Arquitectura del Proyecto

El código fuente sigue una estructura modular organizada en 7 paquetes dentro de `ec.edu.uteq.matriculas`:

```text
src/main/java/ec/edu/uteq/matriculas/
├── component/      # Generador automático de códigos de matrícula (MAT-XXXX)
├── controller/     # Controlador REST (@RestController) con endpoints HTTP
├── dto/            # Objetos de transferencia (RequestDTO, ResponseDTO, PatchDTO)
├── error/          # Excepciones personalizadas y GlobalExceptionHandler (@RestControllerAdvice)
├── model/          # Entidad JPA Matricula mapeada a la tabla 'matriculas'
├── repository/     # Interfaz JpaRepository con consultas derivadas y personalizadas
└── service/        # Lógica de negocio, validaciones y reglas académicas