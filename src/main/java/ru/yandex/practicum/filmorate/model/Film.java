package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.Builder;
import lombok.Value;
import ru.yandex.practicum.filmorate.constraints.MinDate;

/**
 * Film.
 */
@Value
@Builder(toBuilder = true)
public class Film {

    /**
     * идентификатор.
     */
    Long id;

    /**
     * название.
     */
    @NotBlank(message = "Название фильма не может быть пустым")
    String name;

    /**
     * описание.
     */
    @Size(max = 200, message = "максимальная длина описания фильма — 200 символов")
    String description;

    /**
     * дата релиза.
     */
    @MinDate(value = "1895-12-28", message = "дата релиза фильма — не раньше 28 декабря 1895 года")
    @NotNull
    LocalDate releaseDate;

    /**
     * продолжительность фильма в минутах.
     */
    @Positive(message = "Продолжительность фильма должна быть положительной")
    long duration;

    /**
     * id пользователей, поставивших лайк.
     */
    Set<Long> userIds = new HashSet<>();

}
