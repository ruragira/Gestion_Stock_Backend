package bi.pds_gl4_g4.gestion_vente.exception;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String message) {
        super(message);
    }
}
