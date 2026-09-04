package com.infiproton.ai.security;

import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class PhoneRedactionRule implements RedactionRule {
    private static final Pattern PHONE_PATTERN = Pattern.compile("\\+?\\d{10,13}");

    @Override
    public String redact(String text) {
        Matcher matcher = PHONE_PATTERN.matcher(text);
        StringBuffer buffer = new StringBuffer();
        while (matcher.find()) {
            String phone = matcher.group();
            String last4 = phone.substring(phone.length() - 4);

            String masked = "******" + last4;
            matcher.appendReplacement(buffer, masked);
        }
        matcher.appendTail(buffer);
        return buffer.toString();
    }
}
