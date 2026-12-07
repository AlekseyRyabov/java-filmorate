package ru.yandex.practicum.filmorate.constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ru.yandex.practicum.filmorate.validators.MinDateValidator;

/**
 * Аннотация для валидации дат по минимальной границе.
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MinDateValidator.class)
public @interface MinDate {

    String message();
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String value();

}
