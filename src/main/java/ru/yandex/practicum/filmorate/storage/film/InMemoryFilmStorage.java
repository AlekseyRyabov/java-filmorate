package ru.yandex.practicum.filmorate.storage.film;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;

@Component
@Slf4j
public class InMemoryFilmStorage implements FilmStorage {

    private final Map<Long, Film> films = new HashMap<>();

    @Override
    public Film create(Film film) {
        Film newFilm = film.toBuilder()
            .id(getNextId())
            .build();
        films.put(newFilm.getId(), newFilm);
        log.info("Фильм с id {} успешно добавлен", newFilm.getId());
        return newFilm;
    }

    @Override
    public Film update(Film film) {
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

    @Override
    public Collection<Film> findAll() {
        return films.values();
    }

    @Override
    public void addLike(Long filmId, Long userId) {
        if (films.containsKey(filmId)) {
            log.debug("Найден фильм по id {}", filmId);
            films.get(filmId).getUserIds().add(userId);
            log.debug("Лайк фильму по id {} успешно добавлен", filmId);
            return;
        }
        throw new NotFoundException("Фильм с id = " + filmId + " не найден");
    }

    @Override
    public void deleteLike(Long filmId, Long userId) {
        if (films.containsKey(filmId)) {
            log.debug("Найден фильм по id {}", filmId);
            films.get(filmId).getUserIds().remove(userId);
            log.debug("Лайк фильму по id {} успешно удален", filmId);
            return;
        }
        throw new NotFoundException("Фильм с id = " + filmId + " не найден");
    }

    @Override
    public Collection<Film> getTopFilms(Long count) {
        return films.values().stream()
            .sorted(Comparator.comparingInt((Film film) -> film.getUserIds().size()).reversed())
            .limit(count)
            .collect(Collectors.toList());
    }

    @Override
    public Film get(Long filmId) {
        return films.get(filmId);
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
