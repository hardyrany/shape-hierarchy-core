package main.java.com.hardy.shapes.infra.exception;

/**
 * Exceção lançada quando uma forma geométrica é criada com dados inválidos.
 */

public class InvalidShapeException extends RuntimeException {
    public InvalidShapeException(String message) {
        super(message);
    }
}
