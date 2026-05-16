package com.example.railsealgenerator;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class SealSequence {
    private static final Pattern TRAILING_NUMBER = Pattern.compile("^(.*?)(\\d+)$");

    private final String prefix;
    private final int width;
    private BigInteger current;

    SealSequence(String firstSealId) {
        String trimmed = firstSealId == null ? "" : firstSealId.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Enter a starting seal ID.");
        }

        Matcher matcher = TRAILING_NUMBER.matcher(trimmed);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Seal ID must end with a number, for example 10001 or SEAL-0001.");
        }

        prefix = matcher.group(1);
        String number = matcher.group(2);
        width = number.length();
        current = new BigInteger(number);
    }

    String next() {
        String number = current.toString();
        if (number.length() < width) {
            number = repeat("0", width - number.length()) + number;
        }
        current = current.add(BigInteger.ONE);
        return prefix + number;
    }

    private static String repeat(String value, int count) {
        StringBuilder builder = new StringBuilder(value.length() * count);
        for (int i = 0; i < count; i++) {
            builder.append(value);
        }
        return builder.toString();
    }
}
