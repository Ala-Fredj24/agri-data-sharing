package tn.itbs.agri.producteurs.exception;

public class EmailDejaUtiliseException extends RuntimeException {
    public EmailDejaUtiliseException(String email) {
        super("Email deja utilise : " + email);
    }
}
