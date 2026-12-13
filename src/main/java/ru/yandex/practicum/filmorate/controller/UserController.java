package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import java.util.Collection;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.service.user.UserService;

/**
 * Контроллер для сущности User.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/users")
@Slf4j
public class UserController {

    private final UserService userService;

    @GetMapping(value = "/{id}")
    public User get(@PathVariable Long id) {
        log.info("Поступил запрос на получение пользователя по id {}", id);
        return userService.get(id);
    }

    @GetMapping
    public Collection<User> findAll() {
        log.info("Поступил запрос на получение всех пользователей");
        return userService.findAll();
    }

    @GetMapping(value = "/{id}/friends/common/{otherId}")
    public Collection<User> getFriends(@PathVariable Long id, @PathVariable Long otherId) {
        log.info("Поступил запрос на получение общих друзей пользователей с id {}, {}", id, otherId);
        return userService.getMutualFriends(id, otherId);
    }

    @GetMapping(value = "/{id}/friends")
    public Collection<User> getFriends(@PathVariable Long id) {
        log.info("Поступил запрос на получение друзей пользователя с id {}", id);
        return userService.getFriends(id);
    }

    @PostMapping
    public User create(@Valid @RequestBody User user) {
        log.info("Поступил запрос на добавление пользователя с именем {}", user.getName());
        return userService.create(user);
    }

    @PutMapping
    public User update(@Valid @RequestBody User user) {
        log.info("Поступил запрос на обновление данных пользователя с id {}", user.getId());
        return userService.update(user);
    }

    @PutMapping(value = "/{id}/friends/{friendId}")
    public void addFriend(@PathVariable Long id, @PathVariable Long friendId) {
        log.info("Поступил запрос на добавление в друзья пользователя с id {} к пользователю id {}", friendId, id);
        userService.addFriend(id, friendId);
    }

    @DeleteMapping(value = "/{id}/friends/{friendId}")
    public void deleteFriend(@PathVariable Long id, @PathVariable Long friendId) {
        log.info("Поступил запрос на удаление из друзей пользователя с id {} пользователю id {}", id, friendId);
        userService.deleteFriend(id, friendId);
    }

}
