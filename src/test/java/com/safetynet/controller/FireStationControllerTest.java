package com.safetynet.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.model.FireStation;
import com.sefetynet.repository.DataRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/*
 *  Classe de test pour le contrôleur FireStation
 */

@SpringBootTest
@AutoConfigureMockMvc
class FireStationControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockBean private DataRepository dataRepository;

    
    // Teste l’ajout d’une nouvelle caserne avec succès
    @Test
    void testAddFireStation_Success() throws Exception {
        when(dataRepository.getFirestations()).thenReturn(new ArrayList<>());
        var fs = new FireStation("123 Street", "1");

        mockMvc.perform(post("/firestation")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(fs)))
            .andExpect(status().isCreated());
    }
    
    
    //Teste la mise à jour d’une caserne existante
    @Test
    void testUpdateFireStation_Success() throws Exception {
        var list = new ArrayList<FireStation>();
        list.add(new FireStation("123 Street", "1"));
        when(dataRepository.getFirestations()).thenReturn(list);

        var body = new FireStation("IGNORED-BY-UPDATE", "2"); // l’adresse réelle vient du param
        mockMvc.perform(put("/firestation")
                .param("address", "123 Street")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isOk());
    }

    
    //Teste la mise à jour d’une caserne qui n’existe pas
    @Test
    void testUpdateFireStation_NotFound() throws Exception {
        when(dataRepository.getFirestations()).thenReturn(new ArrayList<>());
        var body = new FireStation("X", "9");

        mockMvc.perform(put("/firestation")
                .param("address", "X")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isNotFound());
    }
    
    
    //Teste la suppression d’une caserne par adresse
    @Test
    void testDeleteFireStation_ByAddress_Success() throws Exception {
        var list = new ArrayList<FireStation>();
        list.add(new FireStation("123 Street", "1"));
        when(dataRepository.getFirestations()).thenReturn(list);

        mockMvc.perform(delete("/firestation")
                .param("address", "123 Street"))
            .andExpect(status().isNoContent());
    }

    
    //Teste la suppression d’une caserne par numéro de station
    @Test
    void testDeleteFireStation_ByStation_Success() throws Exception {
        var list = new ArrayList<FireStation>();
        list.add(new FireStation("A", "3"));
        list.add(new FireStation("B", "2"));
        when(dataRepository.getFirestations()).thenReturn(list);

        mockMvc.perform(delete("/firestation")
                .param("station", "3"))
            .andExpect(status().isNoContent());
    }

    
    //Teste la suppression sans fournir d’adresse ou de station
    @Test
    void testDeleteFireStation_NoParam() throws Exception {
        mockMvc.perform(delete("/firestation"))
            .andExpect(status().isBadRequest()); // grâce aux try/catch du contrôleur
    }
}
