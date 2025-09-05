package ru.netology.creditapplication.model;

// Выносим enum в отдельный класс или оставляем здесь
public enum Status {
    IN_PROCESS, APPROVED, DENIED;

    // Метод для преобразования строки в Enum
    public static Status fromString(String value) {
        return Status.valueOf(value.toUpperCase());
    }
}
