package ru.netology.dz_springboot_rest_authorization.service;

import org.springframework.stereotype.Service;
import ru.netology.dz_springboot_rest_authorization.exceptions.InvalidCredentials;
import ru.netology.dz_springboot_rest_authorization.exceptions.UnauthorizedUser;
import ru.netology.dz_springboot_rest_authorization.model.Authorities;
import ru.netology.dz_springboot_rest_authorization.repository.UserRepository;

import java.util.List;

@Service
public class AuthorizationService {
    private final UserRepository userRepository;

    // Конструктор с параметрами для автоматической инжекции репозитория
    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Authorities> getAuthorities(String user, String password) {
        // Если хотя бы одно значение пустое, выбрасывается исключение типа InvalidCredentials
        if (isEmpty(user) || isEmpty(password)) {
            throw new InvalidCredentials("User name or password is empty");
        }

        // Вызываем метод getUserAuthorities() из репозитория, передавая туда полученные учётные данные
        List<Authorities> userAuthorities = userRepository.getUserAuthorities(user, password);
        //Если список ролей пользователя отсутствует или пустой, выбрасывается исключение типа UnauthorizedUser
        if (isEmpty(userAuthorities)) {
            throw new UnauthorizedUser("Unknown user " + user);
        }
        return userAuthorities;
    }

    // Методы проверки строк и списков на пустоту
    private boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private boolean isEmpty(List<?> list) {
        return list == null || list.isEmpty();
    }
}
