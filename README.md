# SwapCloset — Backend 2º DAM
API REST para publicar prendas, solicitar intercambios o prestamos, consultar perfiles, enviar mensajes, valorar y recibir notificaciones.

## Arranque local (Windows)
1. Instalar Docker Desktop y Java 25 (version actual del proyecto).
2. `Copy-Item .env.example .env` y completar DB_PASSWORD con una clave local.
3. `docker compose up -d`.
4. Configurar las variables en IntelliJ o PowerShell:

```powershell
$env:DB_URL = 'jdbc:postgresql://localhost:5433/swapcloset'
$env:DB_USER = 'postgres'
$env:DB_SCHEMA = 'SwapCloset'
$env:DB_PASSWORD = 'TU_CLAVE_LOCAL'
$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
.\mvnw.cmd spring-boot:run
```

La API escucha en 8080. Swagger (si las dependencias se resuelven): http://localhost:8080/swagger-ui.html. Importar `docs/SwapCloset.postman_collection.json` en Postman. Los tokens y contraseñas de la base local no se suben al repositorio.

## Usuarios ficticios
Ana: anagarcia / SwapCloset2026!; carlosp, luciam_art y david_admin: DemoSwap2026! en un volumen nuevo. Configurar las variables de Postman y ejecutar login antes de peticiones privadas. Las fotos de disco deben subirse de nuevo.

## Arquitectura
Controladores REST, servicios con reglas de negocio, repositorios Spring Data JPA, entidades y DTO record. JWT sin sesiones y BCrypt. PostgreSQL 16 en Docker; el puerto 5433 evita conflictos con PostgreSQL local.

## Modelo E/R simplificado
```mermaid
erDiagram
 PERFIL ||--o| USUARIO : identifica
 PERFIL ||--o{ PRENDA : publica
 CATEGORIA ||--o{ PRENDA : clasifica
 PRENDA ||--o{ FOTO : contiene
 PERFIL ||--o{ PERFIL_ESTILO : elige
 ESTILO ||--o{ PERFIL_ESTILO : clasifica
 PERFIL ||--o{ SOLICITUD : solicita
 SOLICITUD ||--o{ SOLICITUD_PRENDA : incluye
 PRENDA ||--o{ SOLICITUD_PRENDA : participa
 SOLICITUD o|--o{ MENSAJE : conversa
 SOLICITUD o|--o{ VALORACION : recibe
 PERFIL ||--o{ NOTIFICACION : recibe
```

## Consultas representativas
| Formato | Repositorio / consulta | Uso |
|---|---|---|
| Q1 | iUsuarioRepository.findByUsernameIgnoreCase | Login |
| Q1 | iPerfilRepository.existsByEmailIgnoreCase | Registro |
| Q1 | iPrendaRepository.existsByCategoria_Id | Borrar categoria |
| Q1 | iSolicitudRepository.findByEstadoAndFechaCreacionBefore | Caducidad |
| Q1 | iSolicitudRepository.findByTipoSolicitudAndEstadoAndFechaFinLessThan | Retrasos |
| Q1 | iSolicitudRepository.findByTipoSolicitudAndEstadoAndFechaFin | Recordatorios |
| Q3 | iInformeRepository.actividad | Informe mensual nativo |
| Q6/Q7 | iPrendaRepository.findAll con Specification y Pageable | Listado filtrado |

## Tareas
TareasProgramadas llama a TareasSolicitudService a las 08:00 (Europe/Madrid). Caduca solicitudes pendientes de mas de siete dias, marca prestamos vencidos y genera recordatorios de devolucion. Configurable con `app.tareas.cron`.

## Alcance y limitaciones
El proyecto utiliza actualmente Java 25 y Spring Boot 4.1.1, en lugar de Java 21 y Boot 3 solicitados. El mapeo de prendas se ha migrado a MapStruct; otros DTO conservan conversiones manuales. La tabla de consultas no certifica el cumplimiento de los ocho formatos. No se ha ejecutado la suite completa ni comprobado todos los flujos en un volumen nuevo. La gestion centralizada cubre excepciones de estado y validacion, no todos los casos exigidos. Las nuevas dependencias y cambios deben compilarse y probarse antes de la entrega.
