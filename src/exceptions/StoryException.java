package exceptions;
public class StoryException extends Exception {
    public StoryException(String m) {
        super(m);
    }
    @Override
    public String getMessage() {
        return "Ошибка сценария: " + super.getMessage();
    }
}