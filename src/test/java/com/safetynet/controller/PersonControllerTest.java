package com.safetynet.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.model.Person;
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
 * Classe de test pour vérifier le fonctionnement des endpoints du contrôleur Person
 */
@SpringBootTest
@AutoConfigureMockMvc
class PersonControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockBean private DataRepository dataRepository;

    
    //Teste l’ajout d’une personne avec succès
    @Test
    void testAddPerson_Success() throws Exception {
        when(dataRepository.getPersons()).thenReturn(new ArrayList<>());
        Person person = new Person("Jean", "Dupont", "1 rue test", "Paris", "75000", "0123456789", "jean@test.com");

        mockMvc.perform(post("/person")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(person)))
            .andExpect(status().isCreated());
    }
    
    
    //Teste la mise à jour d'une personne déjà existante
    @Test
    void testUpdatePerson_Success() throws Exception {
        var existing = new Person("John", "Boyd", "1509 Culver St", "Culver", "97451", "000", "old@email.com");
        var persons = new ArrayList<Person>();
        persons.add(existing);
        when(dataRepository.getPersons()).thenReturn(persons);

        var updated = new Person("John", "Boyd", "NEW Address", "Culver", "97451", "111", "new@email.com");

        mockMvc.perform(put("/person")
                .param("firstName", "John")
                .param("lastName", "Boyd")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updated)))
            .andExpect(status().isOk());
    }

    
    //Teste la mise à jour d’une personne inexistante
    @Test
    void testUpdatePerson_NotFound() throws Exception {
        when(dataRepository.getPersons()).thenReturn(new ArrayList<>());
        var body = new Person("X", "Y", "addr", "city", "00000", "000", "x@y.com");

        mockMvc.perform(put("/person")
                .param("firstName", "X")
                .param("lastName", "Y")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isNotFound());
    }

    
    //Teste la suppression d'une personne existante
    @Test
    void testDeletePerson_Success() throws Exception {
        var persons = new ArrayList<Person>();
        persons.add(new Person("John", "Boyd", "1509 Culver St", "Culver", "97451", "000", "mail@mail.com"));
        when(dataRepository.getPersons()).thenReturn(persons);

        mockMvc.perform(delete("/person")
                .param("firstName", "John")
                .param("lastName", "Boyd"))
            .andExpect(status().isNoContent());
    }
    
    
    //Teste la suppression sans fournir de paramètres
    @Test
    void testDeletePerson_NoParam() throws Exception {
        mockMvc.perform(delete("/person"))
            .andExpect(status().isBadRequest());
    }
}
