package main.java.com.hardy.shapes.infra.handler;

import main.java.com.hardy.shapes.infra.exception.InvalidShapeException;

/**
 * Classe responsável por capturar e formatar as exceções de forma centralizada.
 */

public class GlobalExceptionHandler {

    public static void handleInvalidShape(InvalidShapeException e) {
        System.err.println("[ERROR] Shape Error: " + e.getMessage());
    }

    public static void handleGenericException(Exception e) {
        System.err.println("[ERROR] Unexpect Error: " + e.getMessage());
    }
}
