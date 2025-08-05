package ru.netology.dz_springboot_rest_authorization.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class ErrorHandler {
    // Обработка исключения InvalidCredentials
    @ResponseStatus(HttpStatus.BAD_REQUEST)  // возвращает статус-код 400
    @ExceptionHandler(InvalidCredentials.class)
    @ResponseBody
    public ErrorResponse handleInvalidCredentials(InvalidCredentials ex) {
        return new ErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST.value());
    }

    // Обработка исключения UnauthorizedUser
    @ResponseStatus(HttpStatus.UNAUTHORIZED) // возвращает статус-код 401
    @ExceptionHandler(UnauthorizedUser.class)
    @ResponseBody
    public ErrorResponse handleUnauthorizedUser(UnauthorizedUser ex) {
        System.out.println("Unauthorized access attempt: " + ex.getMessage()); // Логирование события в консоли
        return new ErrorResponse(ex.getMessage(), HttpStatus.UNAUTHORIZED.value());
    }

    // Класс для отправки структуры JSON в ответе
    public static class ErrorResponse {
        private final String message;
        private final int code;

        public ErrorResponse(String message, int code) {
            this.message = message;
            this.code = code;
        }

        public String getMessage() {
            return message;
        }

        public int getCode() {
            return code;
        }
    }
}
