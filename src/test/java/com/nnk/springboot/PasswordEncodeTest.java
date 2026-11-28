
package com.nnk.springboot;

import com.nnk.springboot.domain.User;
import com.nnk.springboot.repositories.UserRepository;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.ConstraintViolation;

import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Set;

@RunWith(SpringRunner.class)
@SpringBootTest
public class PasswordEncodeTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testPassword() {

        var user = userRepository.findByUsername("admin");

        System.out.println("Utilisateur trouvé : " + user.isPresent());

        if (user.isPresent()) {
            String password = user.get().getPassword();

            System.out.println("Hash en base : " + password);

            System.out.println("123456 valide : " +
                    passwordEncoder.matches("123456", password));

            System.out.println("password valide : " +
                    passwordEncoder.matches("password", password));
        }
    }

    @Test
    public void testPasswordComplexity() {

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        User user = new User();

        // Test avec un mot de passe valide
        user.setUsername("test");
        user.setPassword("Bonjour12!");
        user.setFullname("Test User");
        user.setRole("USER");

        Set<ConstraintViolation<User>> violations =
                validator.validate(user);

        System.out.println("Bonjour12! valide : " + violations.isEmpty());

        org.junit.Assert.assertTrue(violations.isEmpty());

        // Test avec un mot de passe sans majuscule
        user.setPassword("bonjour12!");

        violations = validator.validate(user);

        System.out.println("bonjour12! valide : " + violations.isEmpty());

        org.junit.Assert.assertFalse(violations.isEmpty());

        // Test avec un mot de passe sans chiffre
        user.setPassword("Bonjour!!");

        violations = validator.validate(user);

        System.out.println("Bonjour!! valide : " + violations.isEmpty());

        org.junit.Assert.assertFalse(violations.isEmpty());

        // Test avec un mot de passe sans symbole
        user.setPassword("Bonjour123");

        violations = validator.validate(user);

        System.out.println("Bonjour123 valide : " + violations.isEmpty());

        org.junit.Assert.assertFalse(violations.isEmpty());

        // Test avec moins de 8 caractères
        user.setPassword("Bon1!");

        violations = validator.validate(user);

        System.out.println("Bon1! valide : " + violations.isEmpty());

        org.junit.Assert.assertFalse(violations.isEmpty());

        factory.close();
    }
}
