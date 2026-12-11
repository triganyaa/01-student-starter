package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;
import java.util.Locale;

/**
 * Парсер приоритета задачи.
 * Преобразует строковое представление приоритета в перечисление TaskPriority.
 */
@Component
public class TaskPriorityParser {

    /**
     * Разбирает строку в приоритет задачи.
     *
     * @param rawValue исходное строковое значение
     * @return приоритет задачи
     * @throws InvalidTaskPriorityException если значение некорректно
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null; // Или выбросить InvalidTaskPriorityException, если по бизнес-логике null недопустим
        }

        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            // Пробрасываем доменное исключение, сохраняя исходную причину
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
