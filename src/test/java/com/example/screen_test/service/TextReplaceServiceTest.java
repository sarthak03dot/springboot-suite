package com.example.screen_test.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextReplaceServiceTest {

    private final TextReplaceService textReplaceService = new TextReplaceService();

    @Test
    void shouldReplaceFirstAndLastCharacter() {
        String result = textReplaceService.replaceText("hello");

        assertEquals("*ell$", result);
    }

    @Test
    void shouldReturnEmptyStringForTwoCharacters() {
        String result = textReplaceService.replaceText("ab");

        assertEquals("", result);
    }

    @Test
    void shouldThrowExceptionForSingleCharacter() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> textReplaceService.replaceText("a")
        );

        assertEquals("Text must contain at least 2 characters", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForNullText() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> textReplaceService.replaceText(null)
        );

        assertEquals("Text must contain at least 2 characters", exception.getMessage());
    }
}