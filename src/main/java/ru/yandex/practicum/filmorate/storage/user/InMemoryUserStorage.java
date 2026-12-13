package ru.yandex.practicum.filmorate.storage.user;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;

@Component
@Slf4j
public class InMemoryUserStorage implements UserStorage {

    private final Map<Long, User> users = new HashMap<>();

    @Override
    public User create(User user) {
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

    @Override
    public User update(User user) {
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

    @Override
    public Collection<User> findAll() {
        return users.values();
    }

    @Override
    public void addFriend(Long userId, Long friendId) {
        if (users.containsKey(userId) && users.containsKey(friendId)) {
            log.debug("Найдены пользователи для добавления в друзья по id {} и {}", userId, friendId);
            users.get(userId).getFriends().add(friendId);
            log.debug("Пользователь с id {} успешно добавлен в друзья пользователю с id {}", friendId, userId);
            return;
        }
        throw new NotFoundException("Не возможно добавить в друзья, один или оба пользователя не найдены");
    }

    @Override
    public void deleteFriend(Long userId, Long friendId) {
        if (users.containsKey(userId)) {
            log.debug("Найден пользователь с id {}", userId);
            users.get(userId).getFriends().remove(friendId);
            log.debug("Пользователь с id {} успешно удален из друзей пользователя с id {}", friendId, userId);
            return;
        }
        throw new NotFoundException("Не возможно удалить друзей у незарегистированного пользователя");
    }

    @Override
    public Collection<User> getMutualFriends(Long userId1, Long userId2) {
        if (users.containsKey(userId1) && users.containsKey(userId2)) {
            log.debug("Найдены пользователи с id {}, {}", userId1, userId2);
            Set<Long> friendIds1 = users.get(userId1).getFriends();
            Set<Long> friendIds2 = users.get(userId2).getFriends();
            return friendIds1.stream()
                .filter(friendIds2::contains)
                .map(users::get)
                .collect(Collectors.toList());
        }
        throw new NotFoundException("Не возможно найти друзей у незарегистированных пользователей");
    }

    @Override
    public User get(Long userId) {
        return users.get(userId);
    }

    @Override
    public Collection<User> getFriends(Long userId) {
        if (users.containsKey(userId)) {
            log.debug("Найден пользователь с id {}", userId);
            return users.get(userId).getFriends().stream()
                .map(users::get)
                .collect(Collectors.toList());
        }
        throw new NotFoundException("Не возможно найти друзей у незарегистированного пользователя");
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
