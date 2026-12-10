package ru.yandex.practicum.filmorate.model;

import java.time.LocalDate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.validation.DataBinder;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

class UserTest {

    private final SpringValidatorAdapter springValidatorAdapter = createValidator();

    private static SpringValidatorAdapter createValidator() {
        LocalValidatorFactoryBean localValidatorFactoryBean = new LocalValidatorFactoryBean();
        localValidatorFactoryBean.afterPropertiesSet();
        return new SpringValidatorAdapter(localValidatorFactoryBean);
    }

    @Test
    public void isValidUserTest() {
        User user = User.builder()
            .name("")
            .email("ru@ru.ru")
            .login("user")
            .birthday(LocalDate.now())
            .build();
        DataBinder dataBinder = new DataBinder(user);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertFalse(dataBinder.getBindingResult().hasErrors());
    }

    @Test
    public void isInValidBlankEmailTest() {
        User user = User.builder()
            .name("")
            .email("   ")
            .login("user")
            .birthday(LocalDate.now())
            .build();
        DataBinder dataBinder = new DataBinder(user);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("email"));
    }

    @Test
    public void isInValidEmailTest() {
        User user = User.builder()
            .name("")
            .email("@ya.ru")
            .login("user")
            .birthday(LocalDate.now())
            .build();
        DataBinder dataBinder = new DataBinder(user);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("email"));
    }

    @Test
    public void isInValidEmptyLoginTest() {
        User user = User.builder()
            .name("Вася")
            .email("@ya.ru")
            .login("")
            .birthday(LocalDate.now())
            .build();
        DataBinder dataBinder = new DataBinder(user);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("login"));
    }

    @Test
    public void isInValidWhiteSpaceLoginTest() {
        User user = User.builder()
            .name("Вася")
            .email("@ya.ru")
            .login("vasya 2026")
            .birthday(LocalDate.now())
            .build();
        DataBinder dataBinder = new DataBinder(user);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("login"));
    }

    @Test
    public void isInValidBirthDayTest() {
        User user = User.builder()
            .name("Вася")
            .email("@ya.ru")
            .login("vasya2026")
            .birthday(LocalDate.now().plusDays(1))
            .build();
        DataBinder dataBinder = new DataBinder(user);
        dataBinder.addValidators(springValidatorAdapter);
        dataBinder.validate();

        Assertions.assertTrue(dataBinder.getBindingResult().hasErrors());
        Assertions.assertNotNull(dataBinder.getBindingResult().getFieldError("birthday"));
    }

}