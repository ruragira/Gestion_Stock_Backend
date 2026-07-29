// package bi.pds_gl4_g4.gestion_vente.config;

<<<<<<< HEAD
// import bi.pds_gl4_g4.gestion_vente.exception.BadRequestException;
// import bi.pds_gl4_g4.gestion_vente.exception.ResourceNotFoundException;
// import bi.pds_gl4_g4.gestion_vente.security.refreshtoken.TokenRefreshException;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.authentication.BadCredentialsException;
// import org.springframework.security.authentication.DisabledException;
// import org.springframework.web.bind.MethodArgumentNotValidException;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.bind.annotation.RestControllerAdvice;

// import java.time.Instant;
// import java.util.LinkedHashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.stream.Collectors;
=======
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import bi.pds_gl4_g4.gestion_vente.exception.BadRequestException;

@RestControllerAdvice
public class GlobalExceptionHandler {
>>>>>>> main

// @RestControllerAdvice
// public class GlobalExceptionHandler {

//     // ------------------------------------------------- 400 Bad Request
//     @ExceptionHandler(BadRequestException.class)
//     public ResponseEntity<Map<String, Object>> handleBadRequest(BadRequestException ex) {
//         return error(HttpStatus.BAD_REQUEST, "BAD_REQUEST", ex.getMessage());
//     }

//     /** Erreurs de validation Bean Validation (@Valid). */
//     @ExceptionHandler(MethodArgumentNotValidException.class)
//     public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
//         List<String> details = ex.getBindingResult().getFieldErrors().stream()
//                 .map(fe -> fe.getField() + " : " + fe.getDefaultMessage())
//                 .collect(Collectors.toList());
//         Map<String, Object> body = buildBody(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "Données invalides.");
//         body.put("details", details);
//         return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
//     }

//     // ------------------------------------------------- 401 Unauthorized
//     @ExceptionHandler(BadCredentialsException.class)
//     public ResponseEntity<Map<String, Object>> handleBadCredentials(BadCredentialsException ex) {
//         return error(HttpStatus.UNAUTHORIZED, "BAD_CREDENTIALS", "Identifiants invalides.");
//     }

//     /**
//      * Refresh token expiré ou introuvable.
//      * L'utilisateur doit se reconnecter via POST /api/auth/login.
//      */
//     @ExceptionHandler(TokenRefreshException.class)
//     public ResponseEntity<Map<String, Object>> handleTokenRefresh(TokenRefreshException ex) {
//         return error(HttpStatus.UNAUTHORIZED, "TOKEN_REFRESH_FAILED", ex.getMessage());
//     }

//     // ------------------------------------------------- 403 Forbidden
//     @ExceptionHandler(DisabledException.class)
//     public ResponseEntity<Map<String, Object>> handleDisabled(DisabledException ex) {
//         return error(HttpStatus.FORBIDDEN, "ACCOUNT_DISABLED", "Compte désactivé.");
//     }

//     // ------------------------------------------------- 404 Not Found
//     @ExceptionHandler(ResourceNotFoundException.class)
//     public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex) {
//         return error(HttpStatus.NOT_FOUND, "NOT_FOUND", ex.getMessage());
//     }

//     // ------------------------------------------------- 500 Fallback
//     @ExceptionHandler(Exception.class)
//     public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex) {
//         return error(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR",
//                 "Une erreur interne est survenue. Veuillez réessayer.");
//     }

//     // --------------------------------------------------------- helpers
//     private ResponseEntity<Map<String, Object>> error(HttpStatus status, String code, String message) {
//         return ResponseEntity.status(status).body(buildBody(status, code, message));
//     }

//     private Map<String, Object> buildBody(HttpStatus status, String code, String message) {
//         Map<String, Object> body = new LinkedHashMap<>();
//         body.put("timestamp", Instant.now().toString());
//         body.put("status", status.value());
//         body.put("error", code);
//         body.put("message", message);
//         return body;
//     }
// }
