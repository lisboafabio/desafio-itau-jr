package com.example.desafio;

import com.example.desafio.src.adapters.out.persistence.bankAccount.BankAccountTransactionRepository;
import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc

public class BankAccountTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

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
        transactionDTO.setValue(-1);
        transactionDTO.setDate(OffsetDateTime.now().minusDays(1));

        mockMvc.perform(
                post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transactionDTO))
        ).andExpect(status().isUnprocessableEntity());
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

        BankAccountTransactionRepository repository = new BankAccountTransactionRepository();
        repository.store(transactionDTO);

        mockMvc.perform(delete("/transacao"))
                .andExpect(status().isOk());
    }

    @Test
    void deleteBankAccountTransactionUnitTest() throws Exception {
        BankAccountTransactionDTO transactionDTO = new BankAccountTransactionDTO();
        transactionDTO.setValue(100.0);
        transactionDTO.setDate(OffsetDateTime.now().minusDays(1));

        BankAccountTransactionRepository repository = new BankAccountTransactionRepository();
        repository.store(transactionDTO);
        repository.delete();
        assertTrue(repository.getAll().isEmpty());
    }
}
