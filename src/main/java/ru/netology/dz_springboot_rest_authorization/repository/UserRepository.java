package ru.netology.dz_springboot_rest_authorization.repository;

import org.springframework.stereotype.Repository;
import ru.netology.dz_springboot_rest_authorization.model.Authorities;

import java.util.*;

@Repository
public class UserRepository {

    // Симуляция хранения данных о пользователях и их полномочиях
    private Map<String, List<Authorities>> usersDatabase = new HashMap<>();

    public UserRepository() {
        // Добавляем фиктивных пользователей с соответствующими правами
        usersDatabase.put("admin", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE));
        usersDatabase.put("editor", Arrays.asList(Authorities.READ, Authorities.WRITE));
        usersDatabase.put("viewer", Arrays.asList(Authorities.READ));
    }

    public List<Authorities> getUserAuthorities(String user, String password) {
        // Проверка соответствия имени пользователя и пароля
        if ("secret".equals(password)) {
            return usersDatabase.getOrDefault(user, new ArrayList<>());
        }
        return new ArrayList<>();
    }
}
