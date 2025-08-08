package com.safetynet.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.model.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


/*
 * Classe de test pour vérifier que tous les endpoints principaux du contrôleur SafetyNet répondent correctement
 */

@SpringBootTest
@AutoConfigureMockMvc
class SafetyNetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    
    //Teste que l'endpoint /firestation répond correctement
    @Test
    void testFirestationEndpoint() throws Exception {
        mockMvc.perform(get("/firestation")
                .param("stationNumber", "3"))
                .andExpect(status().isOk());
    }

    
    //Teste que l'endpoint /childAlert répond correctement
    @Test
    void testChildAlertEndpoint() throws Exception {
        mockMvc.perform(get("/childAlert")
                .param("address", "1509 Culver St"))
                .andExpect(status().isOk());
    }

    
    //Teste que l'endpoint /phoneAlert répond correctement
    @Test
    void testPhoneAlertEndpoint() throws Exception {
        mockMvc.perform(get("/phoneAlert")
                .param("firestation", "3"))
                .andExpect(status().isOk());
    }

    
    //Teste que l'endpoint /fire répond correctement
    @Test
    void testFireEndpoint() throws Exception {
        mockMvc.perform(get("/fire")
                .param("address", "1509 Culver St"))
                .andExpect(status().isOk());
    }

    
    //Teste que l'endpoint /flood/stations répond correctement
    @Test
    void testFloodEndpoint() throws Exception {
        mockMvc.perform(get("/flood/stations")
                .param("stations", "3"))
                .andExpect(status().isOk());
    }

    
    //Teste que l'endpoint /personInfo répond correctement
    @Test
    void testPersonInfoEndpoint() throws Exception {
        mockMvc.perform(get("/personInfo")
                .param("lastName", "Boyd"))
                .andExpect(status().isOk());
    }

    
    //Teste que l'endpoint /communityEmail répond correctement
    @Test
    void testCommunityEmailEndpoint() throws Exception {
        mockMvc.perform(get("/communityEmail")
                .param("city", "Culver"))
                .andExpect(status().isOk());
    }
}
