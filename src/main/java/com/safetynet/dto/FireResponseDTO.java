package com.safetynet.dto;

import java.util.List;

/**
 * Représente la réponse de l'endpoint  "/fire".
 * @code http://localhost:8080/fire?address=<address>
 */

public class FireResponseDTO {
	
	//Numéro de la caserne de pompiers
	public String station;
	
	//Liste des personnes avec leurs informations médicales
    public List<PersonMedicalInfo> persons;
    
    
    //Constructeur permetteant de créer l'objet fireResponseDTO
    public FireResponseDTO(String station, List<PersonMedicalInfo> persons) {
        this.station = station;
        this.persons = persons;
    }

}
