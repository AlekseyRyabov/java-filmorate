package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;

/**
 * Контроллер для сущности Film.
 */
@RestController
@RequestMapping(value = "/films")
@Slf4j
public class FilmController {

    private final Map<Long, Film> films = new HashMap<>();

    @GetMapping
    public Collection<Film> findAll() {
        log.info("Поступил запрос на получение всех фильмов");
        return films.values();
    }

    @PostMapping
    public Film create(@Valid @RequestBody Film film) {
        log.info("Поступил запрос на добавление фильма с названием {}", film.getName());
        Film newFilm = film.toBuilder()
            .id(getNextId())
            .build();
        films.put(newFilm.getId(), newFilm);
        log.info("Фильм с id {} успешно добавлен", newFilm.getId());
        return newFilm;
    }

    @PutMapping
    public Film update(@Valid @RequestBody Film film) {
        log.info("Поступил запрос на обновление фильма с id {}", film.getId());
        if (film.getId() == null) {
            throw new ValidationException("Id должен быть указан");
        }
        if (films.containsKey(film.getId())) {
            log.debug("Найден фильм по id {}", film.getId());
            Film old = films.get(film.getId());
            log.debug("Фильм до обновления - {}", old);
            Film newFilm = old.toBuilder()
                .name(film.getName())
                .description(film.getDescription())
                .duration(film.getDuration())
                .releaseDate(film.getReleaseDate())
                .build();
            films.put(film.getId(), newFilm);
            return newFilm;
        }
        throw new NotFoundException("Фильм с id = " + film.getId() + " не найден");
    }

    private long getNextId() {
        long currentMaxId = films.keySet()
            .stream()
            .mapToLong(id -> id)
            .max()
            .orElse(0);
        log.debug("Текущий id фильма - {}", currentMaxId);
        return ++currentMaxId;
    }

}
