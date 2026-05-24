package com.example.screen_test.controller;

import com.example.screen_test.service.TextReplaceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TextReplaceController.class)
class TextReplaceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TextReplaceService textReplaceService;

    @Test
    void shouldReturnModifiedText() throws Exception {
        when(textReplaceService.replaceText("hello"))
                .thenReturn("*ell$");

        mockMvc.perform(get("/api/v1/replace")
                        .param("text", "hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("*ell$"));
    }

    @Test
    void shouldReturnOkWithEmptyBodyForTwoCharacters() throws Exception {
        when(textReplaceService.replaceText("ab"))
                .thenReturn("");

        mockMvc.perform(get("/api/v1/replace")
                        .param("text", "ab"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }
}