package com.example.screen_test.controller;

import com.example.screen_test.service.TextReplaceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class TextReplaceController {

    private final TextReplaceService textReplaceService;

    public TextReplaceController(TextReplaceService textReplaceService) {
        this.textReplaceService = textReplaceService;
    }

    @GetMapping("/replace")
    public ResponseEntity<String> replaceText(@RequestParam String text) {

        String result = textReplaceService.replaceText(text);

        if (result.isEmpty()) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.ok(result);
    }
}