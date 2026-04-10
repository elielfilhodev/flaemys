package com.flaemysport.portfolio.util;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public final class SlugUtil {

    private static final Pattern NON_LATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s_]+");

    private SlugUtil() {
    }

    public static String slugify(String input) {
        if (input == null || input.isBlank()) {
            return "item";
        }
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        String withoutDiacritics = normalized.replaceAll("\\p{M}+", "");
        String lower = withoutDiacritics.toLowerCase(Locale.ROOT);
        String replaced = WHITESPACE.matcher(lower).replaceAll("-");
        String cleaned = NON_LATIN.matcher(replaced).replaceAll("");
        cleaned = cleaned.replaceAll("-+", "-").replaceAll("^-|-$", "");
        return cleaned.isEmpty() ? "item" : cleaned;
    }
}
