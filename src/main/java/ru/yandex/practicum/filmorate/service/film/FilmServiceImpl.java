package ru.yandex.practicum.filmorate.service.film;

import jakarta.validation.ValidationException;
import java.util.Collection;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.storage.film.FilmStorage;
import ru.yandex.practicum.filmorate.storage.user.UserStorage;

@Service
@RequiredArgsConstructor
@Slf4j
public class FilmServiceImpl implements FilmService {

    private final FilmStorage filmStorage;
    private final UserStorage userStorage;

    @Override
    public Film create(Film film) {
        return filmStorage.create(film);
    }

    @Override
    public Film update(Film film) {
        if (film.getId() == null) {
            throw new ValidationException("Id фильма должен быть указан");
        }
        return filmStorage.update(film);
    }

    @Override
    public Collection<Film> findAll() {
        return filmStorage.findAll();
    }

    @Override
    public void addLike(Long filmId, Long userId) {
        if (userId == null || filmId == null) {
            throw new ValidationException("Id пользователя и фильма для добавления лайка должны быть указаны");
        }
        if (userExists(userId)) {
            filmStorage.addLike(filmId, userId);
        }
    }

    private boolean userExists(Long userId) {
        User user = userStorage.get(userId);
        if (user != null) {
            log.debug("Найден пользователь с id {}", userId);
            return true;
        }
        log.debug("Не найден пользователь с id {}", userId);
        throw new NotFoundException(String.format("Не найден пользователь с id %d", userId));
    }

    @Override
    public void deleteLike(Long filmId, Long userId) {
        if (userId == null || filmId == null) {
            throw new ValidationException("Id пользователя и фильма для удаления лайка должны быть указаны");
        }
        if (userExists(userId)) {
            filmStorage.deleteLike(filmId, userId);
        }
    }

    @Override
    public Collection<Film> getTopFilms(Long count) {
        if (count < 0) {
            throw new ValidationException("Количество топ фильмов должно быть положительным");
        }
        return filmStorage.getTopFilms(count);
    }

    @Override
    public Film get(Long filmId) {
        if (filmId == null) {
            throw new ValidationException("Id фильма должен быть указан");
        }
        Film film = filmStorage.get(filmId);
        if (film != null) {
            log.debug("Найден фильм по id {}", filmId);
            return film;
        }
        throw new NotFoundException(String.format("Не найден фильм по id %d", filmId));
    }

}
