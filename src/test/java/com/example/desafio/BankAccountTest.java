package com.example.desafio;

import com.example.desafio.src.adapters.out.persistence.bankAccount.BankAccountTransactionRepository;
import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.core.util.Json;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc

public class BankAccountTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BankAccountTransactionRepository repository;

    @BeforeEach
    void setUp() {
        repository.delete();
    }

    @Test
    void storeBankAccountTransaction() throws Exception {
        BankAccountTransactionDTO transactionDTO = new BankAccountTransactionDTO();
        transactionDTO.setValue(100.0);
        transactionDTO.setDate(OffsetDateTime.now().minusDays(1));

        mockMvc.perform(
                    post("/transacao")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(transactionDTO))
        ).andExpect(status().isNoContent());
    }

    @Test
    void failedToStoreBankAccountTransactionWithDateOnFuture() throws Exception {
        BankAccountTransactionDTO transactionDTO = new BankAccountTransactionDTO();
        transactionDTO.setValue(100.0);
        transactionDTO.setDate(OffsetDateTime.now().plusDays(1));

        mockMvc.perform(
                post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transactionDTO))
        ).andExpect(status().isUnprocessableEntity());
    }

    @Test
    void failedToStoreBankAccountTransactionWithNegativeValue() throws Exception {
        BankAccountTransactionDTO transactionDTO = new BankAccountTransactionDTO();
        transactionDTO.setValue(-0.1);
        transactionDTO.setDate(OffsetDateTime.now().minusDays(1));

        mockMvc.perform(
                post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transactionDTO))
        )
        .andExpect(status().isUnprocessableEntity())
        .andExpect(jsonPath("$.value").value("O valor não pode ser negativo"));
    }

    @Test
    void failedToStoreBankAccountTransactionWithoutPayload() throws Exception {
        mockMvc.perform(
                post("/transacao")
        ).andExpect(status().isBadRequest());
    }

    @Test
    void deleteBankAccountTransaction() throws Exception {
        BankAccountTransactionDTO transactionDTO = new BankAccountTransactionDTO();
        transactionDTO.setValue(100.0);
        transactionDTO.setDate(OffsetDateTime.now().minusDays(1));

        repository.store(transactionDTO);
        assertFalse(repository.getAll().isEmpty());
        mockMvc.perform(delete("/transacao"))
                .andExpect(status().isOk());
        repository.delete();
        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void getStatisticBankAccountTransactionWithoutSomeTransaction() throws Exception {
        mockMvc.perform( get("/estatistica").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0))
                .andExpect(jsonPath("$.sum").value(0))
                .andExpect(jsonPath("$.avg").value(0))
                .andExpect(jsonPath("$.min").value(0))
                .andExpect(jsonPath("$.max").value(0));
    }

    @Test
    void getStatisticBankAccountTransactionWithSomeTransaction() throws Exception {

        BankAccountTransactionDTO firstTransactionDTO = new BankAccountTransactionDTO();
        firstTransactionDTO.setValue(100.0);
        firstTransactionDTO.setDate(OffsetDateTime.now().minusSeconds(50));

        BankAccountTransactionDTO secondTransactionDTO = new BankAccountTransactionDTO();
        secondTransactionDTO.setValue(150.0);
        secondTransactionDTO.setDate(OffsetDateTime.now().minusSeconds(50));

        repository.store(firstTransactionDTO);
        repository.store(secondTransactionDTO);

        mockMvc.perform(get("/estatistica").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(2))
                .andExpect(jsonPath("$.sum").value(250))
                .andExpect(jsonPath("$.avg").value(125))
                .andExpect(jsonPath("$.min").value(100))
                .andExpect(jsonPath("$.max").value(150));
    }
}
