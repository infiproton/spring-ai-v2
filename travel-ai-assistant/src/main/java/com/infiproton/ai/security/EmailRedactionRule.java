package com.infiproton.ai.security;

import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class EmailRedactionRule implements RedactionRule {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("\\b([A-Za-z0-9._%+-]+)@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})\\b");

    @Override
    public String redact(String text) {
        Matcher matcher =  EMAIL_PATTERN.matcher(text);

        StringBuffer buffer = new StringBuffer();
        while(matcher.find()) {
            String domain = matcher.group(2);
            matcher.appendReplacement(buffer, "***@" + domain);
        }
        matcher.appendTail(buffer);

        return buffer.toString();
    }
}
