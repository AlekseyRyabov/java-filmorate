package ru.yandex.practicum.filmorate.service.user;

import jakarta.validation.ValidationException;
import java.util.Collection;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.storage.user.UserStorage;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserStorage userStorage;

    @Override
    public User create(User user) {
        return userStorage.create(user);
    }

    @Override
    public User update(User user) {
        if (user.getId() == null) {
            throw new ValidationException("Id пользователя должен быть указан");
        }
        return userStorage.update(user);
    }

    @Override
    public Collection<User> findAll() {
        return userStorage.findAll();
    }

    @Override
    public void addFriend(Long userId, Long friendId) {
        if (userId == null || friendId == null) {
            throw new ValidationException("Id пользователя и id друга для добавления должны быть указаны");
        }
        userStorage.addFriend(userId, friendId);
        log.info("Пользователь с id {} добавлен в друзья к пользователю с id {}", friendId, userId);
        userStorage.addFriend(friendId, userId);
        log.info("Пользователь с id {} добавлен в друзья к пользователю с id {}", userId, friendId);
    }

    @Override
    public void deleteFriend(Long userId, Long friendId) {
        if (userId == null || friendId == null) {
            throw new ValidationException("Id пользователя и id друга для удаления должны быть указаны");
        }
        userStorage.deleteFriend(userId, friendId);
        log.info("Пользователь с id {} удален из друзей пользователя с id {}", friendId, userId);
        userStorage.deleteFriend(friendId, userId);
        log.info("Пользователь с id {} удален из друзей пользователя с id {}", userId, friendId);
    }

    @Override
    public Collection<User> getMutualFriends(Long userId1, Long userId2) {
        if (userId1 == null || userId2 == null) {
            throw new ValidationException("Id пользователей для поиска общих друзей должны быть указаны");
        }
        return userStorage.getMutualFriends(userId1, userId2);
    }

    @Override
    public User get(Long userId) {
        if (userId == null) {
            throw new ValidationException("Id пользователя должен быть указан");
        }
        User user = userStorage.get(userId);
        if (user != null) {
            log.debug("Найден пользователь по id {}", userId);
            return user;
        }
        throw new NotFoundException(String.format("Не найден пользователь по id %d", userId));
    }

    @Override
    public Collection<User> getFriends(Long userId) {
        if (userId == null) {
            throw new ValidationException("Id пользователя должен быть указан");
        }
        return userStorage.getFriends(userId);
    }

}
