package com.safetynet.controller;

import com.safetynet.model.FireStation;
import com.safetynet.service.SafetyNetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;


 /*Contrôleur qui gère les casernes de pompiers (FireStation). Permet d'ajouter, mettre à jour et supprimer
 * les liens entre une adresse et un numéro de caserne.
 */
 
@RestController
@RequestMapping("/firestation")
public class FireStationController {

    
     //Service métier pour gérer les casernes et leurs mappings.
    private final SafetyNetService service;


      //Constructeur d’injection du service.
     public FireStationController(SafetyNetService service) {
        this.service = service;
    }


     //Ajoute un nouveau mapping entre une adresse et un numéro de caserne.
    @PostMapping
    public ResponseEntity<?> addFireStation(@RequestBody FireStation fireStation) {
        try {
            FireStation added = service.addFireStation(fireStation);
            return ResponseEntity.status(HttpStatus.CREATED).body(added);
        } catch (IllegalArgumentException e) {
            // Exemple : "Un mapping existe déjà pour cette adresse"
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        }
    }

  
     //Met à jour un mapping existant identifié par son adresse.
     @PutMapping
    public ResponseEntity<?> updateFireStation(
            @RequestParam String address,
            @RequestBody FireStation fireStation) {
        try {
        	
            FireStation updated = service.updateFireStation(address, fireStation);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            
        	//Exemple : "Aucun mapping trouvé pour cette adresse"
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        }
    }

    
   
     //Supprime un mapping existant par adresse ou par numéro de caserne.
    @DeleteMapping
    public ResponseEntity<?> deleteFireStation(
            @RequestParam(required = false) String address,
            @RequestParam(required = false) Integer station) {
        try {
        	
            service.deleteFireStation(address, station);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            // "Spécifiez soit une adresse, soit un numéro de station" -> 400
            if (e.getMessage() != null && e.getMessage().contains("Spécifiez soit")) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }
            
            // "Aucun mapping trouvé" -> 404
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Erreur de sauvegarde");
        }
    }
}
