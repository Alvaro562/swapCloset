package es.safareyes.safareyes.excepciones;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;
import java.util.LinkedHashMap;
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ProblemDetail> estado(ResponseStatusException ex) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(ex.getStatusCode(),
            ex.getReason() == null ? "No se puede completar la operacion" : ex.getReason());
        return ResponseEntity.status(ex.getStatusCode()).body(problema);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> validacion(MethodArgumentNotValidException ex) {
        var errores = new LinkedHashMap<String,String>();
        ex.getBindingResult().getFieldErrors().forEach(e -> errores.put(e.getField(), e.getDefaultMessage()));
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"Datos de entrada incorrectos");
        problema.setProperty("errores", errores);
        return ResponseEntity.badRequest().body(problema);
    }
}
