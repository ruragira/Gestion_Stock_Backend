// package bi.pds_gl4_g4.gestion_vente.config;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.authentication.BadCredentialsException;
// import org.springframework.security.authentication.DisabledException;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.bind.annotation.RestControllerAdvice;

// import bi.pds_gl4_g4.gestion_vente.exception.BadRequestException;

// @RestControllerAdvice
// public class GlobalExceptionHandler {

//     @ExceptionHandler(BadCredentialsException.class)
//     public ResponseEntity<?> handleBadCredentials(BadCredentialsException ex) {
//         //ErrorResponse error = new ErrorResponse(401, "BAD_CREDENTIALS", "Identifiants invalides");
//         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getLocalizedMessage());
//     }

//     @ExceptionHandler(DisabledException.class)
//     public ResponseEntity<?> handleDisabled(DisabledException ex) {
//         //ErrorResponse error = new ErrorResponse(403, "ACCOUNT_DISABLED", "Compte désactivé");
//         return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
//     }

//     @ExceptionHandler(BadRequestException.class)
//     public ResponseEntity<?> handleBadRequest(BadRequestException ex) {
//         //ErrorResponse error = new ErrorResponse(400, "BAD_REQUEST", ex.getMessage());
//         return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
//     }
// }
