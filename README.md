# Cat Breeds Application

Esta es una aplicación Full Stack que utiliza **Arquitectura Hexagonal** en el Backend (Spring Boot 17) y **Arquitectura Limpia** en el Frontend (Angular 17).

## Arquitectura

### Backend (Arquitectura Hexagonal)
Se ha implementado el patrón de puertos y adaptadores:
- **Domain:** Contiene las entidades de negocio (`User`, `Breed`, `CatImage`) y los **Ports** (Interfaces) que definen el contrato de entrada y salida.
- **Application:** Implementa los casos de uso (`AuthUseCaseImpl`, `GetBreedsUseCaseImpl`, etc.). Esta capa depende únicamente de los puertos definidos en el dominio.
- **Infrastructure:** Contiene los adaptadores externos (JPA para persistencia, RestTemplate para TheCatAPI) y la configuración de seguridad (JWT, BCrypt).

**Inversión de Dependencia:** Los servicios de la capa `Application` inyectan las interfaces (`Ports`) del `Domain`. Las implementaciones concretas de estos puertos se encuentran en `Infrastructure` y son inyectadas en tiempo de ejecución por Spring, cumpliendo con el principio de que la infraestructura depende de la aplicación/dominio y no al revés.

### Frontend (Angular)
- **Módulos:** Organizado por módulos funcionales (`Auth`, `Breeds`, `Shared`).
- **Componentes Standalone:** Se han utilizado componentes independientes para mayor modularidad.
- **Seguridad:** Interceptor de JWT para adjuntar el token en cada petición y Guard de rutas para proteger las vistas privadas.

## Tecnologías
- **Backend:** Java 17, Spring Boot 3.1.5, Spring Security, JPA, H2 Database, JJWT, Lombok, Mockito.
- **Frontend:** Angular 17, RxJS, Reactive Forms.
- **DevOps:** Docker, Docker Compose.

## Cómo ejecutar

### Prerrequisitos
- Docker y Docker Compose instalados.

### Pasos
1. Clonar el repositorio.
2. En la raíz del proyecto, ejecutar:
   ```bash
   docker-compose up --build
   ```
3. Acceder a la aplicación:
   - Frontend: `http://localhost`
   - Backend API: `http://localhost:8080`
   - H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:catdb`, User: `sa`, Pass: `password`)

## Endpoints Principales
- `POST /auth/register`: Registro de usuario.
- `POST /auth/login`: Login y obtención de JWT.
- `GET /breeds`: Listado de todas las razas (Protegido).
- `GET /breeds/search?query={q}`: Búsqueda de razas (Protegido).
- `GET /imagesbybreedid?breed_id={id}`: Imágenes de una raza (Protegido).

## Tests
Para ejecutar los tests del backend:
```bash
cd cat-backend
mvn test
```
Se han incluido tests unitarios para los casos de uso principales utilizando Mockito.
