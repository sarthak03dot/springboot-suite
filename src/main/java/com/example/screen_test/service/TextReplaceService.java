package com.example.screen_test.service;

import org.springframework.stereotype.Service;

@Service
public class TextReplaceService {

    public String replaceText(String text) {

        if (text == null || text.length() < 2) {
            throw new IllegalArgumentException("Text must contain at least 2 characters");
        }

        if (text.length() == 2) {
            return "";
        }

        return "*" + text.substring(1, text.length() - 1) + "$";
    }
}