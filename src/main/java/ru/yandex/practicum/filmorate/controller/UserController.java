package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;

/**
 * Контроллер для сущности User.
 */
@RestController
@RequestMapping(value = "/users")
@Slf4j
public class UserController {

    private final Map<Long, User> users = new HashMap<>();

    @GetMapping
    public Collection<User> findAll() {
        log.info("Поступил запрос на получение всех пользователей");
        return users.values();
    }

    @PostMapping
    public User create(@Valid @RequestBody User user) {
        log.info("Поступил запрос на добавление пользователя с именем {}", user.getName());
        User newUser = user.toBuilder()
            .id(getNextId())
            .name(
                StringUtils.hasLength(user.getName())
                    ? user.getName()
                    : user.getLogin()
            )
            .build();
        users.put(newUser.getId(), newUser);
        log.info("Пользователь с id - {} успешно добавлен", newUser.getId());
        return newUser;
    }

    @PutMapping
    public User update(@Valid @RequestBody User user) {
        log.info("Поступил запрос на обновление данных пользователя с id {}", user.getId());
        if (user.getId() == null) {
            throw new ValidationException("Id пользователя должен быть указан");
        }
        if (users.containsKey(user.getId())) {
            log.debug("Найден пользователь по id {}", user.getId());
            User old = users.get(user.getId());
            log.debug("Пользователь до обновления - {}", old);
            User newUser = old.toBuilder()
                .login(user.getLogin())
                .name(
                    StringUtils.hasLength(user.getName())
                        ? user.getName()
                        : user.getLogin()
                )
                .birthday(user.getBirthday())
                .email(user.getEmail())
                .build();
            users.put(user.getId(), newUser);
            return newUser;
        }
        throw new NotFoundException("Пользователь с id = " + user.getId() + " не найден");
    }

    private long getNextId() {
        long currentMaxId = users.keySet()
            .stream()
            .mapToLong(id -> id)
            .max()
            .orElse(0);
        log.debug("Текущий id пользователя - {}", currentMaxId);
        return ++currentMaxId;
    }

}
