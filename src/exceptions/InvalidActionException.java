package exceptions;

public class InvalidActionException extends RuntimeException {
    public InvalidActionException(String m) {
        super("Критическая ошибка действия: " + m);
    }
}