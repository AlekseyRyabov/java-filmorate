package ru.yandex.practicum.filmorate.storage.user;

import java.util.Collection;
import ru.yandex.practicum.filmorate.model.User;

/**
 * Сервис взаимодействия с хранилищем пользователей.
 */
public interface UserStorage {

    User create(User user);

    User update(User user);

    Collection<User> findAll();

    void addFriend(Long userId, Long friendId);

    void deleteFriend(Long userId, Long friendId);

    Collection<User> getMutualFriends(Long userId1, Long userId2);

    User get(Long userId);

    Collection<User> getFriends(Long userId);
}
