package ma.ensate.bibliotheque.exceptions;

public class EmailDejaExisteException extends Exception {
    public EmailDejaExisteException(String message) {
        super(message);
    }
}