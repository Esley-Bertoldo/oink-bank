
package com.banco.sistema_bancario.service;

import org.springframework.stereotype.Component;

@Component
public class AccountNumberGenerator {

    public String generate(Long clientId) {

        // Algoritmo de Luhn

        if (clientId == null || clientId < 1 || clientId > 99_999_999L) {
            throw new IllegalArgumentException(
                    "Não foi possível gerar o número da conta."
            );
        }

        String number = String.format("%08d", clientId);

        int sum = 0;

        for (int i = number.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(number.charAt(i));

            if ((number.length() - 1 - i) % 2 == 0) {
                digit *= 2;

                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
        }

        int checkDigit = (10 - (sum % 10)) % 10;

        return number + "-" + checkDigit;
    }
}
