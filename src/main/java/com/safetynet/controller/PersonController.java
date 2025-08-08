package com.safetynet.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.safetynet.model.Person;
import com.safetynet.service.SafetyNetService;

/*
 * Contrôleur pour gérer les personnes (Person).
 * Permet d'ajouter, modifier et supprimer une personne dans le système.
 */
@RestController
@RequestMapping("/person")
public class PersonController {
    
 
     //Service qui contient la logique métier.
    private final SafetyNetService service;

    
     //Constructeur pour injecter le service.
     public PersonController(SafetyNetService service) {
        this.service = service;
    }


     // Ajoute une nouvelle personne.
    @PostMapping
    public ResponseEntity<?> addPerson(@RequestBody Person person) {
        try {
            Person savedPerson = service.addPerson(person);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedPerson);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

 
    
    
     //Met à jour une personne existante.
     @PutMapping
    public ResponseEntity<?> updatePerson(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestBody Person person) {
        try {
            Person updatedPerson = service.updatePerson(firstName, lastName, person);
            return ResponseEntity.ok(updatedPerson);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
     
     

    
     //Supprime une personne.
    @DeleteMapping
    public ResponseEntity<?> deletePerson(
            @RequestParam String firstName,
            @RequestParam String lastName) {
        try {
            service.deletePerson(firstName, lastName);
            return ResponseEntity.noContent().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
