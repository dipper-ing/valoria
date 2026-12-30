# VALORIA — Contexto del proyecto para Claude Code

> Este archivo se lee automáticamente al iniciar una sesión de Claude Code en este repo.
> Mantenlo actualizado a medida que avanza el proyecto — es la fuente de verdad del contexto.
>
> Documentos fuente completos en `docs/`: `requisitos.md` (RF/RNF + reglas de negocio),
> `historias-usuario.md` (26 HUs), `api-contrato.md` (18 endpoints), `modelo-datos.md` (ERD),
> `diagrama-clases.md`, `arquitectura.md`.
>
> **Para quien edite esto (persona o Claude):** el trabajo de **las dos personas** del equipo
> debe quedar reflejado aquí. Al empezar una sesión, después de `git pull`, se revisa
> `git log` y los archivos nuevos (`backend/` y `frontend/`) y se actualizan las secciones 4, 14
> y 16 con lo que la otra persona agregó. Así el contexto queda igual en ambos clones.

## 1. Qué es VALORIA

VALORIA es una aplicación web de hábitos y metas personales con estética de videojuego RPG
pixel-art. Es un proyecto académico de dos estudiantes de Ingeniería en Sistemas (8vo semestre)
desarrollado durante vacaciones como reto de aprendizaje full stack y pieza de portafolio.

Cada hábito real del usuario se convierte en una **misión**. La constancia se representa como
una **racha** (llama que crece o se apaga). Las metas grandes a largo plazo son **jefes** que
solo se derrotan completando suficientes misiones vinculadas. El usuario sube de **nivel**,
gana **XP y oro**, y desbloquea **insignias**.

**Objetivo del reto**: vivir un ciclo completo de desarrollo de software como en la industria
(descubrimiento → diseño → construcción → pruebas → despliegue), con Scrum real y roles rotativos.

## 2. Equipo y roles

Dos desarrolladores rotando cada sprint (1 semana) por los seis roles: Scrum Master, Product
Owner, Frontend, Backend, Base de Datos, DevOps/Azure. Ningún rol es fijo de una persona.

## 3. Stack técnico

| Capa | Tecnología |
|---|---|
| Backend | Java 17 + Spring Boot (Web, JPA, Security, Validation) |
| Base de datos | PostgreSQL |
| Seguridad | Spring Security + JWT + OAuth2 con Google |
| Frontend | React + Vite |
| Integración externa | Google Calendar API |
| Nube (backend + DB) | Microsoft Azure (App Service, Azure Database for PostgreSQL) |
| Nube (frontend) | Vercel |
| CI/CD | GitHub Actions |
| Documentación de API | OpenAPI/Swagger (`springdoc-openapi`) |

## 4. Estado actual del checklist (por fases)

- [x] **Fase 0 — Preparación del equipo**: roles definidos, tablero Scrum, Definition of Ready
      y Definition of Done acordados (ver sección 5), duración de sprint: 1 semana.
- [x] **Fase 1 — Descubrimiento y requisitos**: visión de producto redactada, roles de usuario
      dentro de la app definidos (Jugador/Administrador, ver sección 8), 26 Historias de Usuario
      redactadas y priorizadas en 8 épicas (ver sección 6).
- [x] **Fase 2 — Diseño**: arquitectura general definida, modelo entidad-relación completo,
      diagrama de clases/paquetes del backend, contrato de API con 18 endpoints documentado
      en OpenAPI (`openapi.yaml` en la raíz del repo). Pendiente dentro de esta fase: wireframes
      visuales en Figma (el sistema de diseño conceptual ya está definido, ver sección 9).
- [~] **Fase 3 — Configuración técnica** (en progreso, avanzando en paralelo con Fase 4 — no es
      estrictamente secuencial): [x] proyecto Spring Boot (`backend/`, Java 17 + Maven),
      [x] PostgreSQL local vía Docker Compose, [x] proyecto frontend React+Vite (`frontend/`,
      PR #7, Joselito). Pendiente: [ ] recursos en Azure, [ ] pipeline CI/CD, [ ] credenciales
      OAuth2 de Google. Se retoman cuando el backend tenga algo real que desplegar.
- [~] **Fase 4 — Backend** (en progreso): [x] entidad JPA `Usuario` + enum `Role` (tabla creada
      vía `ddl-auto=update`), [x] `POST /auth/registro` funcionando de punta a punta y probado en
      Postman (Controller → Service → Repository, BCrypt, DTOs de entrada/salida, manejo global
      de errores 400/409), [x] Spring Security + `JwtService` (jjwt 0.13.0) + `POST /auth/login`
      + registro que devuelve token: **HU-01 y HU-02 completas** (PR #6), [x] filtro JWT
      (`JwtAuthenticationFilter` + `UsuarioDetailsService`), 401 sin token (`AuthenticationEntryPoint`)
      y `POST /auth/logout` (HU-03) como primer endpoint protegido, [x] CORS (PR #7, Joselito).
      [x] `Personaje` + catálogos `CLASE_PERSONAJE` y `NIVEL` (HU-05, HU-07), [x] crear y listar
      misiones (HU-08, HU-09), [x] completar misión con XP, oro, subida de nivel y rachas
      (HU-11 a HU-14). **El backend del MVP está completo.** Pendiente: HU-06, HU-10, HU-15
      (usar poción), jefes, insignias, admin, login con Google y documentación Swagger.
- [~] **Fase 5 — Frontend** (en progreso, a cargo de Joselito): [x] proyecto `frontend/` (React 19 +
      Vite), [x] pantalla de registro y login conectada a `POST /auth/registro` y `POST /auth/login`
      (PR #7), con mensajes por campo y token guardado en `localStorage`. Pendiente: pantallas
      de hoja de personaje, misiones, mapa y perfil, uso del token en rutas protegidas y
      estética pixel-RPG completa (ver sección 12). Detalle de cómo correrlo en la sección 16.
- [ ] **Fase 6 — Integraciones externas**: sincronización de misiones con Google Calendar.
- [ ] **Fase 7 — Pruebas**: Postman, JUnit + Mockito, pruebas de integración, QA manual.
- [ ] **Fase 8 — Despliegue**: Azure App Service, Azure Database for PostgreSQL, Azure Static
      Web Apps, dominio/HTTPS, monitoreo.
- [ ] **Fase 9 — Cierre y portafolio**: README, demo en video, retrospectiva, publicación.

## 5. Definition of Ready / Definition of Done

**Definition of Ready** (antes de meter una historia al sprint):
- Formato "Como/Quiero/Para" + criterios de aceptación definidos
- PO y devs entienden la historia igual
- Endpoints/pantallas/tablas involucradas identificadas
- Sin dependencias bloqueantes
- Estimación asignada (S/M/L)

**Definition of Done** (para cerrar una historia):
- Cumple los criterios de aceptación
- Corre sin errores en local
- Endpoint probado en Postman / frontend probado con datos reales
- Pull Request revisado por el compañero
- Sin credenciales ni llaves hardcodeadas
- No rompe funcionalidad existente
- README actualizado si aplica

## 6. Épicas y features

| Épica | Features |
|---|---|
| EP-01 Cuenta y autenticación | FE-01 Registro/login propio + JWT · FE-02 Login con Google |
| EP-02 Personaje | FE-03 Creación/edición de personaje · FE-04 Hoja de personaje |
| EP-03 Misiones y progreso | FE-05 Gestión de misiones · FE-06 Completar misión y XP/oro · FE-07 Subida de nivel |
| EP-04 Racha | FE-08 Registro/ruptura de racha · FE-09 Sistema de poción |
| EP-05 Jefes (metas) | FE-10 Gestión de metas · FE-11 Vinculación misión↔meta · FE-12 Derrota del jefe |
| EP-06 Logros e insignias | FE-13 Otorgamiento de insignias · FE-14 Visualización en perfil |
| EP-07 Google Calendar | FE-15 Conectar/desconectar cuenta · FE-16 Sincronizar misión→evento |
| EP-08 Administración | FE-17 Panel de estadísticas · FE-18 Rol y permisos de administrador |

26 Historias de Usuario en total (HU-01 a HU-26), todas con criterios de aceptación definidos.
MVP priorizado para el alcance de vacaciones: HU-01, 02, 05, 07, 08, 09, 11, 12, 13, 14 (auth
propio + personaje + misiones + XP/nivel + racha básica). El resto (Google login, jefes,
insignias, Calendar, admin) es extensión sobre ese MVP.

## 7. Modelo de datos (resumen — ver ERD completo en `docs/modelo-datos.md`)

Entidades: `USUARIO`, `PERSONAJE`, `CLASE_PERSONAJE`, `NIVEL`, `MISION`, `META`, `MISION_META`,
`INSIGNIA`, `PERSONAJE_INSIGNIA`.

Puntos clave del diseño:
- `USUARIO` 1:1 `PERSONAJE` — un personaje por usuario.
- `CLASE_PERSONAJE` y `NIVEL` son catálogos propios (no texto libre) para que el admin los
  gestione sin tocar código.
- `PERSONAJE` 1:N `MISION` y 1:N `META`.
- `MISION` N:N `META` vía tabla intermedia `MISION_META` (campo `dano_por_completar`).
- `PERSONAJE` N:N `INSIGNIA` vía tabla intermedia `PERSONAJE_INSIGNIA`.
- `MISION.google_event_id` guarda el ID del evento de Calendar vinculado (para poder
  editarlo/eliminarlo desde la app).
- `PERSONAJE.pociones_disponibles` soporta el sistema de "perdón de racha" (HU-15).
- Buenas prácticas pendientes de aplicar en el script SQL: `estado`/`frecuencia` como ENUM o
  CHECK, columnas `created_at`/`updated_at` en todas las tablas, restricción de unicidad en
  `MISION_META` (mision_id+meta_id) y `PERSONAJE_INSIGNIA` (personaje_id+insignia_id).

### Reglas de negocio ya definidas

- **Poción (HU-15)**: se otorga 1 poción cada vez que `racha_general_dias` llega a un múltiplo
  de 7. Al usarla, no se rompe la racha aunque no se complete la misión ese día.
- **Daño al jefe (RF07)**: fijo según la frecuencia de la misión (ej. diaria = 5, semanal = 15;
  valores exactos a afinar en balanceo), guardado en `MISION_META.dano_por_completar`. La
  derrota se evalúa con `vida_actual <= 0`, no `== 0` (el jefe puede caer con daño de sobra).
- **Curva de XP por nivel (HU-12)**: `xp_requerido(nivel) = round(100 * nivel^1.5)`.

## 8. Roles dentro de la aplicación (no confundir con roles del equipo)

| Acción | Jugador | Administrador |
|---|---|---|
| Crear/editar sus misiones | Sí | Sí |
| Ver hoja de personaje propia | Sí | Sí |
| Ver datos de otros usuarios | No | Sí |
| Administrar catálogo (clases, niveles, logros) | No | Sí |
| Sincronizar con Google Calendar | Sí | Sí |
| Desactivar cuentas | No | Sí |

Implementación: enum `Role { PLAYER, ADMIN }` en `Usuario`. Registro normal siempre asigna
`PLAYER`. El primer `ADMIN` se crea manualmente en base de datos. Endpoints administrativos
protegidos con `@PreAuthorize("hasRole('ADMIN')")`.

## 9. Arquitectura

Capas del backend, en orden de flujo de una petición autenticada:

```
Cliente (React) → Security (JWT filter) → Controller → Service → Repository → PostgreSQL
```

- El Controller nunca toca el Repository directamente — siempre pasa por el Service.
- `GoogleCalendarService` es el único componente que además de hablar con la base de datos,
  habla con una API externa (Google Calendar).
- Todo el backend corre en Azure App Service; la base de datos en Azure Database for
  PostgreSQL; el frontend se despliega en **Vercel** (fuera de Azure — requiere configurar
  CORS en el backend para el dominio de Vercel).

Mapa de componentes por épica (Controller → Service → Repository), ya definido para EP-01,
EP-02, EP-03, EP-05 y EP-06. EP-07 (Calendar) y EP-08 (Admin) reutilizan repositorios
existentes en vez de tener los suyos propios.

## 10. Contrato de API

18 endpoints documentados — ver `docs/api-contrato.md` (resumen navegable) y
`docs/VALORIA_contrato_API.pdf` (documento original). El `openapi.yaml` formal en OpenAPI 3.0
**aún no existe**: se generará con `springdoc-openapi` a partir de las anotaciones del código
durante la Fase 4, en vez de escribirse a mano por adelantado.

Convenciones:
- Recursos en **plural** (`/misiones`, no `/mision`).
- El verbo de la acción va en el **método HTTP**, nunca en la URL.
- Acciones que no son CRUD puro se modelan como sub-recurso: `POST /misiones/{id}/completar`.
- Todos los endpoints requieren JWT (`Authorization: Bearer <token>`) excepto
  `/auth/registro`, `/auth/login` y `/auth/google`.

## 11. Traducción de mecánicas (gamificación) — para nombrar clases/variables con sentido

| Concepto real | En el código / dominio |
|---|---|
| Hábito o tarea | Misión (`Mision`) |
| Constancia diaria | Racha (`rachaDias`) |
| Categoría del hábito | Clase de personaje (Guerrero=físico, Mago=estudio, Clérigo=bienestar, Pícaro=hábitos rápidos) |
| Completar tarea | XP y oro (`xpRecompensa`, `oroRecompensa`) |
| Progreso acumulado | Nivel (`nivel`, tabla `NIVEL` con `xp_requerido`) |
| Meta grande a largo plazo | Jefe / Meta (`Meta`, con `vidaTotal`/`vidaActual`) |
| Logro especial | Insignia (`Insignia`) |
| Perdonar una falla | Poción (`pocionesDisponibles`) |

## 12. Dirección de arte (para el frontend)

Estética RPG pixel-art de 16-bits, no minimalismo. Paleta base:

| Uso | Color |
|---|---|
| Fondo | `#14131F` |
| Panel | `#2C2412` |
| Oro / XP | `#E8B23A` |
| Vida / daño | `#7B2D3D` |
| Éxito | `#4CAF7D` |
| Maná / info | `#3A6EA5` |

Tipografía pixel (ej. Press Start 2P) solo para títulos cortos; tipografía legible para
párrafos. Marcos tipo "ventana de diálogo" de RPG: bordes gruesos, esquinas cuadradas, sombras
duras sin blur. Barra de vida/XP segmentada, no lisa.

## 13. Convenciones de código a seguir

- snake_case en la base de datos, camelCase en Java/JS, PascalCase en nombres de clase.
- Nombres de variables y entidades en español, alineados con el dominio (`Mision`, `Personaje`,
  `Meta`), no traducidos a inglés a medias.
- Sin credenciales, contraseñas ni llaves hardcodeadas — todo por variables de entorno.
- Cálculos de recompensa (XP, oro, daño a jefes) siempre en el backend, nunca confiando en
  valores enviados desde el frontend.

## 14. Siguiente paso inmediato

Frontend del MVP (Joselito o quien tenga el rol): crear personaje, hoja de personaje, lista de
misiones y completar misión, consumiendo los endpoints de `docs/api-contrato.md` (sección
"Detalle de los endpoints del MVP"). Si `GET /personajes/me` responde 404, mandar a crear el
personaje. En backend siguen HU-10 (editar/eliminar misión), HU-06 y HU-15.

Decisiones tomadas al implementar el MVP (revisables por el equipo):
- Recompensas (XP/oro) por frecuencia: única 50/20, diaria 25/10, semanal 100/40.
- `xp_actual` es XP total acumulado; `NIVEL.xp_requerido` es el total para alcanzar ese nivel.
- "Día" y "semana" (lunes a domingo) se calculan en `app.zona-horaria` (`America/Bogota`).
- Las rachas rotas se calculan al leer; no hay tarea programada.
- En riesgo: falta cumplir el ciclo y quedan 6 h (diaria) o 24 h (semanal).

Pendientes menores: en Azure definir `JWT_SECRET` real (y `APP_ZONA_HORARIA` si cambia).

## 15. Troubleshooting (problemas ya resueltos, para no repetir el diagnóstico)

**Error `FATAL: la autentificación password falló para el usuario "valoria"` al correr el
backend, con Docker Compose ya levantado y el `.env` con los valores correctos.**

Causa más común: **otro PostgreSQL corriendo en el puerto 5432 por fuera de Docker** (un
PostgreSQL instalado nativo en Windows de otro proyecto) — el backend termina conectándose a
ese Postgres nativo en vez de al contenedor `valoria-postgres`, y sus credenciales no coinciden.
Pasó tanto con Juan José como con Joselito.

Cómo diagnosticarlo y arreglarlo:
1. Revisar "Servicios" de Windows por algo como `postgresql-x64-...` corriendo, y detenerlo
   (o desinstalarlo si no se usa para nada más).
2. Si el error persiste después de eso, verificar que no haya una variable de entorno real
   `DB_USERNAME`/`DB_PASSWORD` en el sistema (`echo $env:DB_PASSWORD` en PowerShell) o en el
   Run/Debug Configuration de IntelliJ (Edit Configurations → Environment variables) que esté
   pisando el valor de respaldo de `application.properties`.
3. Si se corrigió el `.env` **después** de que el contenedor ya se había creado una vez: no
   basta con `docker compose up -d` de nuevo — Postgres solo aplica `POSTGRES_PASSWORD` la
   primera vez que crea el volumen. Hay que forzar la recreación completa:
   `docker compose down -v` (el `-v` sí borra el volumen, a diferencia del `down` normal) y
   luego `docker compose up -d`.

## 16. Frontend (`frontend/`): estado y cómo correrlo

React 19 + Vite, a cargo de Joselito (PR #7). Hoy cubre solo el flujo de autenticación.

```powershell
cd frontend
npm install
Copy-Item .env.example .env
npm run dev
```

La app queda en `http://localhost:5173` y necesita el backend corriendo en `http://localhost:8080`.
`VITE_API_URL` (en `frontend/.env`) cambia la URL del backend sin tocar código.

- **Estructura:** `src/App.jsx` (pantalla de registro y login), `src/services/authService.js`
  (`register`, `login`, `getAuthHeaders`), `src/assets/` (imágenes), `src/App.css` e `index.css`.
- **Sesión:** el JWT se guarda en `localStorage` como `valoria_token` y el usuario como
  `valoria_user`. `getAuthHeaders()` devuelve `{ Authorization: 'Bearer <token>' }` para rutas
  protegidas. El logout del frontend borra ambas claves (el backend no guarda sesiones).
- **Errores:** el frontend lee `mensaje` y `errores` (por campo) de la respuesta del backend; por
  eso todos los errores de la API deben conservar la forma `{ status, mensaje, errores }`.
- **CORS:** el backend acepta solo el origen definido en `app.cors.allowed-origin`
  (`${FRONTEND_URL:http://localhost:5173}`); al desplegar en Vercel se define `FRONTEND_URL`.
- **Lint:** `npm run lint` (oxlint).
- **Pendiente:** decidir si el token seguirá en `localStorage` (queda al alcance de XSS) o pasa a
  cookies `HttpOnly`; manejar el 401 del backend llevando a la persona al login.
