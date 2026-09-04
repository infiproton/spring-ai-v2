package com.infiproton.ai.security;

import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class PassportRedactionRule implements RedactionRule {
    private static final Pattern PASSPORT_PATTERN =
            Pattern.compile("\\b[A-Z][0-9]{6,8}\\b");

    @Override
    public String redact(String text) {
        Matcher matcher = PASSPORT_PATTERN.matcher(text);
        StringBuffer buffer = new StringBuffer();
        while (matcher.find()) {
            String passport = matcher.group();
            String masked = passport.charAt(0) + "******";
            matcher.appendReplacement(buffer, masked);
        }

        matcher.appendTail(buffer);
        return buffer.toString();
    }
}
