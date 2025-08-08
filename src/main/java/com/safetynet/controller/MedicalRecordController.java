package com.safetynet.controller;

import com.safetynet.model.MedicalRecord;
import com.safetynet.service.SafetyNetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

/*
 * Contrôleur qui gère les dossiers médicaux (MedicalRecord).
 * Permet d'ajouter, modifier et supprimer un dossier médical d'une personne.
 */
@RestController
@RequestMapping("/medicalRecord")
public class MedicalRecordController {

    
     // Service qui contient la logique métier.
     private final SafetyNetService service;

    
     //Constructeur pour injecter le service.
     public MedicalRecordController(SafetyNetService service) {
        this.service = service;
    }


     //Ajoute un nouveau dossier médical.
     @PostMapping
    public ResponseEntity<?> addMedicalRecord(@RequestBody MedicalRecord medicalRecord) {
        try {
            MedicalRecord added = service.addMedicalRecord(medicalRecord);
            return ResponseEntity.status(HttpStatus.CREATED).body(added);
        } catch (IllegalArgumentException e) {
            // Exemple : "Un dossier médical existe déjà"
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        }
    }


     //Met à jour un dossier médical existant.
    @PutMapping
    public ResponseEntity<?> updateMedicalRecord(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestBody MedicalRecord medicalRecord) {
        try {
            MedicalRecord updated = service.updateMedicalRecord(firstName, lastName, medicalRecord);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
        	
            // Exemple : "Dossier médical non trouvé"
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        }
    }

  
     //Supprime un dossier médical.
    @DeleteMapping
    public ResponseEntity<?> deleteMedicalRecord(
            @RequestParam String firstName,
            @RequestParam String lastName) {
        try {
            service.deleteMedicalRecord(firstName, lastName);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
        	
            // Exemple : "Dossier médical non trouvé"
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        }
    }
}
