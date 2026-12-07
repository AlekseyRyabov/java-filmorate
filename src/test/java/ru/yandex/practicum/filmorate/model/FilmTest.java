package ru.yandex.practicum.filmorate.model;

import java.time.LocalDate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.validation.DataBinder;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

class FilmTest {

    private final SpringValidatorAdapter springValidatorAdapter = createValidator();

    private static SpringValidatorAdapter createValidator() {
        LocalValidatorFactoryBean localValidatorFactoryBean = new LocalValidatorFactoryBean();
        localValidatorFactoryBean.afterPropertiesSet();
        return new SpringValidatorAdapter(localValidatorFactoryBean);
    }

    @Test
    public void isValidFilmTest() {
        Film film = Film.builder()
            .releaseDate(LocalDate.now())
            .name("Новый фильм")
            .duration(90)
            .description("Только вышел")
            .build();
        DataBinder dataBinder = new DataBinder(film);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertFalse(dataBinder.getBindingResult().hasErrors());
    }

    @Test
    public void isInValidNullNameTest() {
        Film film = Film.builder()
            .releaseDate(LocalDate.now())
            .duration(90)
            .description("Только вышел")
            .build();
        DataBinder dataBinder = new DataBinder(film);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("name"));
    }

    @Test
    public void isInValidEmptyNameTest() {
        Film film = Film.builder()
            .releaseDate(LocalDate.now())
            .name("   ")
            .duration(90)
            .description("Только вышел")
            .build();
        DataBinder dataBinder = new DataBinder(film);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("name"));
    }

    @Test
    public void isInValidDescriptionTest() {
        Film film = Film.builder()
            .releaseDate(LocalDate.now())
            .name("Новый фильм")
            .duration(90)
            .description("Здесь очень много символов для очень полробного описания фильма, его жанра, сюжета, "
                             + "списка актеров, списка создателей, перечесление всех второстепенных ролей, "
                             + "а если быть очень точным, двести один симв")
            .build();
        DataBinder dataBinder = new DataBinder(film);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("description"));
    }

    @Test
    public void isInValidReleaseDateTest() {
        Film film = Film.builder()
            .releaseDate(LocalDate.of(1895, 12, 27))
            .name("Новый фильм")
            .duration(90)
            .description("Хороший фильм")
            .build();
        DataBinder dataBinder = new DataBinder(film);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("releaseDate"));
    }

    @Test
    public void isInValidDurationTest() {
        Film film = Film.builder()
            .releaseDate(LocalDate.of(1895, 12, 28))
            .name("Новый фильм")
            .duration(0)
            .description("Хороший фильм")
            .build();
        DataBinder dataBinder = new DataBinder(film);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("duration"));
    }

}