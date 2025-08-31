package com.example.password_generator.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class PasswordRequest {
    @Min(value = 6, message = "O comprimento da senha deve ser no mínimo 6 caracteres.")
    @Max(value = 32, message = "O comprimento da senha não pode exceder 32 caracteres.")

    private int length; // tamanho da senha
    private boolean includeUppercase; // Se deve incluir letras maiúsculas (true/false)
    private boolean includeLowercase; // Se deve incluir letras minúsculas (true/false)
    private boolean includeNumbers; // Se deve incluir números (true/false)
    private boolean includeSymbols; // Se deve incluir símbolos (true/false)

    @AssertTrue(message = "Pelo menos uma opção (maiúsculas, minúsculas, números ou símbolos) deve ser selecionada.")
    public boolean isAtLeastOneOptionSelected() {
        return includeUppercase || includeLowercase || includeNumbers || includeSymbols;
    }

    // Getters and Setters
    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean isIncludeUppercase() {
        return includeUppercase;
    }

    public void SetIncludeUppercase(boolean includeUppercase) {
        this.includeUppercase = includeUppercase;
    }

    public boolean isIncludeLowercase() {
        return includeLowercase;
    }

    public void SetIncludeLowercase(boolean includeLowercase) {
        this.includeLowercase = includeLowercase;
    }

    public boolean isIncludeNumbers() {
        return includeNumbers;
    }

    public void setIncludeNumbers(boolean includeNumbers) {
        this.includeNumbers = includeNumbers;
    }

    public boolean isIncludeSymbols() {
        return includeSymbols;
    }

    public void setIncludeSymbols(boolean includeSymbols) {
        this.includeSymbols = includeSymbols;
    }
}
