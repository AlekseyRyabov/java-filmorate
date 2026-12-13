package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.Builder;
import lombok.Value;

/**
 * User.
 */
@Value
@Builder(toBuilder = true)
public class User {

    /**
     * идентификатор.
     */
    Long id;

    /**
     * электронная почта.
     */
    @Email(message = "электронная почта должна содержать символ @ и соответствовать паттерну")
    @NotBlank(message = "электронная почта не может быть пустой")
    String email;

    /**
     * логин пользователя.
     */
    @NotBlank(message = "логин не может быть пустым")
    @Pattern(regexp = "\\S+", message = "логин не должен содержать пробелы")
    String login;

    /**
     * имя для отображения.
     */
    String name;

    /**
     * дата рождения.
     */
    @PastOrPresent(message = "дата рождения не может быть в будущем")
    @NotNull
    LocalDate birthday;

    /**
     * Id друзей.
     */
    Set<Long> friends = new HashSet<>();

}
