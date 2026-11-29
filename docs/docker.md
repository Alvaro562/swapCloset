# Base de datos de desarrollo con Docker

PostgreSQL 16, puerto local 5433 para no interferir con PostgreSQL 17 existente.

1. Copiar `.env.example` a `.env` y elegir una contraseña local. No subir `.env` a Git.
2. Ejecutar `docker compose up -d`.
3. Configurar IntelliJ: DB_URL=jdbc:postgresql://localhost:5433/swapcloset, DB_USER=postgres, DB_PASSWORD=la elegida, DB_SCHEMA=SwapCloset y JWT_SECRET existente.
4. Usuarios de demostración: anagarcia, carlosp, luciam_art, david_admin. Contraseña exclusiva de datos ficticios: DemoSwap2026!

Los scripts se ejecutan únicamente al inicializar un volumen vacío. No borran la base local. Los datos conservan los IDs y duplicados originales; se han sustituido los hashes y correos de prueba. Las fotos locales requieren volver a subir archivos. No se ha ejecutado Docker en el entorno de generación.

Ana utiliza `SwapCloset2026!`; los demas usuarios de prueba conservan `DemoSwap2026!`.
