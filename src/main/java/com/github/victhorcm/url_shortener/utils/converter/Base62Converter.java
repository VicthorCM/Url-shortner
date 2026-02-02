package com.github.victhorcm.url_shortener.utils.converter;

import org.springframework.stereotype.Component;

@Component
public class Base62Converter {

    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int BASE = ALPHABET.length();

    public static String fromBase10(long num) {
        if (num == 0) return String.valueOf(ALPHABET.charAt(0));

        StringBuilder shortCode = new StringBuilder();
        while (num > 0) {
            shortCode.append(ALPHABET.charAt((int) (num % BASE)));
            num /= BASE;
        }
        return shortCode.reverse().toString();
    }
}
