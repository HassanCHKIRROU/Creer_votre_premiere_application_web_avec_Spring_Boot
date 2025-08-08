package com.safetynet.dto;

import java.util.List;


/*Représente la réponse pour l'URL :
*http://localhost:8080/flood/stations?stations=<a list of station_numbers>
*/
public class FloodResponseDTO {
	
	//Adresse du foyer couvert par la caserne 
	public String address;
	
	//Numéro de la caserne qui couvre cette adresse
    public String station;
    
    //Liste des habitants de cette adresse avec leurs infos médicales
    public List<PersonMedicalInfo> householdMembers;
    
    //constructeur
    public FloodResponseDTO(String address, String station, List<PersonMedicalInfo> householdMembers) {
        this.address = address;
        this.station = station;
        this.householdMembers = householdMembers;
    }

}
