package ru.yandex.practicum.filmorate.service.film;

import java.util.Collection;
import ru.yandex.practicum.filmorate.model.Film;

/**
 * Сервис по работе с фильмами.
 */
public interface FilmService {

    /**
     * Создание фильма.
     *
     * @param film новый фильм.
     */
    Film create(Film film);

    /**
     * Обновление фильма.
     *
     * @param film измененный фильм.
     */
    Film update(Film film);

    /**
     * Получение всех фильмов.
     *
     * @return все сохраненные фильмы.
     */
    Collection<Film> findAll();

    /**
     * Добавление лайка фильму.
     *
     * @param filmId идетификатор фильма
     * @param userId идентификатор пользователя
     */
    void addLike(Long filmId, Long userId);

    /**
     * Удаление лайка у фильма.
     *
     * @param filmId идетификатор фильма
     * @param userId идентификатор пользователя
     */
    void deleteLike(Long filmId, Long userId);

    /**
     * Получение топ фильмов по количеству лайков.
     *
     * @param count количество лучших фильмов
     * @return топ фильмов
     */
    Collection<Film> getTopFilms(Long count);

    /**
     * Получение фильма по id
     *
     * @param filmId идентификатор фильма
     */
    Film get(Long filmId);
}
