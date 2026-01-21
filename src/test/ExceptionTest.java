package test;

import exceptions.InvalidActionException;
import exceptions.StoryException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExceptionTest {
    @Test
    void testInvalidActionExceptionMessage() {
        InvalidActionException ex = new InvalidActionException("тест");
        assertTrue(ex.getMessage().contains("Критическая ошибка действия:"), "Должен быть префикс");
    }

    @Test
    void testStoryExceptionMessage() {
        StoryException ex = new StoryException("сюжетная ошибка");
        assertTrue(ex.getMessage().contains("Ошибка сценария:"), "Должен быть префикс");
    }
}