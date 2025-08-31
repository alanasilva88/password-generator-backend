package com.example.password_generator.service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.password_generator.dto.PasswordRequest;

@Service
public class PasswordService {
    private static String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static String NUMBERS = "0123456789";
    private static String SYMBOLS = "!@#$%^&*()-_=+[]{}|;:,.<>?";

    // Vamos usar um gerador de números aleatórios seguro
    private final SecureRandom random = new SecureRandom();

    public String generatePassword(PasswordRequest request) {
        StringBuilder characterPool = new StringBuilder();
        List<Character> passwordChars = new ArrayList<>();

        if (request.isIncludeLowercase()) {
            characterPool.append(LOWERCASE);
            passwordChars.add(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        }
        if (request.isIncludeUppercase()) {
            characterPool.append(UPPERCASE);
            passwordChars.add(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        }
        if (request.isIncludeNumbers()) {
            characterPool.append(NUMBERS);
            passwordChars.add(NUMBERS.charAt(random.nextInt(NUMBERS.length())));
        }
        if (request.isIncludeSymbols()) {
            characterPool.append(SYMBOLS);
            passwordChars.add(SYMBOLS.charAt(random.nextInt(SYMBOLS.length())));
        }
        if (characterPool.length() == 0) {
            characterPool.append(LOWERCASE);
            characterPool.append(UPPERCASE);
            characterPool.append(NUMBERS);
        }

        // Preenche o restante da senha
        for (int i = passwordChars.size(); i < request.getLength(); i++) {
            int randomIndex = random.nextInt(characterPool.length());
            passwordChars.add(characterPool.charAt(randomIndex));
        }

        // Embaralha a lista para evitar que os caracteres obrigatórios fiquem sempre no começo
        Collections.shuffle(passwordChars, random);

        // Converte a lista de caracteres de volta para uma string
        StringBuilder password = new StringBuilder(request.getLength());
        for (char c : passwordChars) {
            password.append(c);
        }
        return password.toString();
    }
}
