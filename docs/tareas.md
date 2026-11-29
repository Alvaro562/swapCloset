# Tareas programadas
`TareasProgramadas.revisarSolicitudes()` llama a `TareasSolicitudService.revisar()` diariamente a las 08:00. Para pruebas locales se puede establecer `app.tareas.cron=0 */1 * * * *` en application.properties y restaurarlo despues. La tarea modifica datos: probar en una base de desarrollo. Las notificaciones se crean mediante crearUnaVez para evitar duplicados.
