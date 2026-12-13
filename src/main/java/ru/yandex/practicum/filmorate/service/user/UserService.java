package ru.yandex.practicum.filmorate.service.user;

import java.util.Collection;
import ru.yandex.practicum.filmorate.model.User;

/**
 * Сервис по работе с пользователями.
 */
public interface UserService {

    /**
     * Создание пользователя.
     *
     * @param user новый пользователь
     */
    User create(User user);

    /**
     * Обновление пользователя.
     *
     * @param user измененный пользователь
     */
    User update(User user);

    /**
     * Получение всех пользователей.
     *
     * @return все сохраненные пользователи
     */
    Collection<User> findAll();

    /**
     * Добавление в друзья друг к другу.
     *
     * @param userId первый пользователь
     * @param friendId второй пользователь
     */
    void addFriend(Long userId, Long friendId);

    /**
     * Удаление из друзей.
     *
     * @param userId первый пользователь
     * @param friendId второй пользователеь
     */
    void deleteFriend(Long userId, Long friendId);

    /**
     * Получение общих друзей двух пользователей.
     *
     * @param userId1 первый пользователь
     * @param userId2 второй пользователь
     */
    Collection<User> getMutualFriends(Long userId1, Long userId2);

    /**
     * Получение пользователя по идентификатору
     *
     * @param userId идентификатор пользователя
     */
    User get(Long userId);

    /**
     * Получение друзей пользователя.
     *
     * @param userId идентификатор пользователя
     */
    Collection<User> getFriends(Long userId);
}
