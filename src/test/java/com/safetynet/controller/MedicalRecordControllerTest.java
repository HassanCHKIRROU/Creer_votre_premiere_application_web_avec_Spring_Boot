package com.safetynet.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.model.MedicalRecord;
import com.sefetynet.repository.DataRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


/*
 * Classe de test pour vérifier le fonctionnement du contrôleur MedicalRecord
 */
@SpringBootTest
@AutoConfigureMockMvc
class MedicalRecordControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockBean private DataRepository dataRepository;

    
    //Teste l’ajout d’un dossier médical avec succès
    @Test
    void testAddMedicalRecord_Success() throws Exception {
        when(dataRepository.getMedicalrecords()).thenReturn(new ArrayList<>());
        var mr = new MedicalRecord("John", "Doe", "01/01/2000", List.of(), List.of());

        mockMvc.perform(post("/medicalRecord")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(mr)))
            .andExpect(status().isCreated());
    }

    
    //Teste la mise à jour d’un dossier médical existant
    @Test
    void testUpdateMedicalRecord_Success() throws Exception {
        var list = new ArrayList<MedicalRecord>();
        list.add(new MedicalRecord("John", "Doe", "01/01/1990", List.of("a"), List.of("b")));
        when(dataRepository.getMedicalrecords()).thenReturn(list);

        var updated = new MedicalRecord("IGNORED", "IGNORED", "02/02/1992", List.of("x"), List.of("y"));

        mockMvc.perform(put("/medicalRecord")
                .param("firstName", "John")
                .param("lastName", "Doe")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updated)))
            .andExpect(status().isOk());
    }

    
    //Teste la mise à jour d’un dossier qui n’existe pas
    @Test
    void testUpdateMedicalRecord_NotFound() throws Exception {
        when(dataRepository.getMedicalrecords()).thenReturn(new ArrayList<>());
        var body = new MedicalRecord("X", "Y", "01/01/2000", List.of(), List.of());

        mockMvc.perform(put("/medicalRecord")
                .param("firstName", "X")
                .param("lastName", "Y")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isNotFound());
    }

    
    //Teste la suppression d’un dossier médical existant
    @Test
    void testDeleteMedicalRecord_Success() throws Exception {
        var list = new ArrayList<MedicalRecord>();
        list.add(new MedicalRecord("John", "Doe", "01/01/1990", List.of(), List.of()));
        when(dataRepository.getMedicalrecords()).thenReturn(list);

        mockMvc.perform(delete("/medicalRecord")
                .param("firstName", "John")
                .param("lastName", "Doe"))
            .andExpect(status().isNoContent());
    }

    
    //Teste la suppression sans fournir les paramètres requis
    @Test
    void testDeleteMedicalRecord_NoParam() throws Exception {
        mockMvc.perform(delete("/medicalRecord"))
            .andExpect(status().isBadRequest());
    }
}
