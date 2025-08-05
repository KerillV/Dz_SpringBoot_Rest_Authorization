package ru.netology.dz_springboot_rest_authorization.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.dz_springboot_rest_authorization.model.Authorities;
import ru.netology.dz_springboot_rest_authorization.service.AuthorizationService;

import java.util.List;

@RestController
public class AuthorizationController {
    AuthorizationService service;

    // Конструктор с параметром сервиса для автоподстановки
    public AuthorizationController(AuthorizationService service) {
        this.service = service;
    }

    @GetMapping("/authorize")
    // получает имя пользователя и пароль через параметры запроса и делегирует обработку сервиса AuthorizationService
    public List<Authorities> getAuthorities(
            @RequestParam("user") String user,
            @RequestParam("password") String password) {
        return service.getAuthorities(user, password);
    }
}