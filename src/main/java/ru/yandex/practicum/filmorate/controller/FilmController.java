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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.service.film.FilmService;

/**
 * Контроллер для сущности Film.
 */
@RestController
@RequestMapping(value = "/films")
@RequiredArgsConstructor
@Slf4j
public class FilmController {

    private final FilmService filmService;

    @GetMapping(value = "/{id}")
    public Film get(@PathVariable Long id) {
        log.info("Поступил запрос на получение фильма по id {}", id);
        return filmService.get(id);
    }

    @GetMapping
    public Collection<Film> findAll() {
        log.info("Поступил запрос на получение всех фильмов");
        return filmService.findAll();
    }

    @GetMapping(value = "/popular")
    public Collection<Film> getTopFilms(@RequestParam(defaultValue = "10") Long count) {
        log.info("Поступил запрос на получение топ {} фильмов", count);
        return filmService.getTopFilms(count);
    }

    @PostMapping
    public Film create(@Valid @RequestBody Film film) {
        log.info("Поступил запрос на добавление фильма с названием {}", film.getName());
        return filmService.create(film);
    }

    @PutMapping
    public Film update(@Valid @RequestBody Film film) {
        log.info("Поступил запрос на обновление фильма с id {}", film.getId());
        return filmService.update(film);
    }

    @PutMapping(value = "/{id}/like/{userId}")
    public void addLike(@PathVariable Long id, @PathVariable Long userId) {
        log.info("Поступил запрос на добавление лайка фильму с id {} пользователем с id {}", id, userId);
        filmService.addLike(id, userId);
    }

    @DeleteMapping(value = "/{id}/like/{userId}")
    public void deleteLike(@PathVariable Long id, @PathVariable Long userId) {
        log.info("Поступил запрос на удалеие лайка фильму с id {} пользователем с id {}", id, userId);
        filmService.deleteLike(id, userId);
    }

}
