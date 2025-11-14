package ru.neoflex.practice.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@WebMvcTest(CalcController.class)
public class CalcControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testPlus() throws Exception {
        mockMvc.perform(get("/plus/5/3"))
                .andExpect(status().isOk())
                .andExpect(content().string("8"));
    }

    @Test
    public void testMinus() throws Exception {
        mockMvc.perform(get("/minus/10/4"))
                .andExpect(status().isOk())
                .andExpect(content().string("6"));
    }

    @Test
    public void testPlusWithNegativeNumbers() throws Exception {
        mockMvc.perform(get("/plus/-5/3"))
                .andExpect(status().isOk())
                .andExpect(content().string("-2"));
    }

    @Test
    public void testMinusWithNegativeNumbers() throws Exception {
        mockMvc.perform(get("/minus/5/-3"))
                .andExpect(status().isOk())
                .andExpect(content().string("8"));
    }

    @Test
    public void testPlusWithZero() throws Exception {
        mockMvc.perform(get("/plus/0/0"))
                .andExpect(status().isOk())
                .andExpect(content().string("0"));
    }

    @Test
    public void testMinusWithZero() throws Exception {
        mockMvc.perform(get("/minus/10/0"))
                .andExpect(status().isOk())
                .andExpect(content().string("10"));
    }
}