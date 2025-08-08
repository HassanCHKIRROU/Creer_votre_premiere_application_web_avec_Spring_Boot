package com.safetynet.dto;

/*Représente la liste des numéros de téléphone associés à une adresse
 * Cette classe est utilisée dans la réponse de l'endpoint
 * @Code: http://localhost:8080/phoneAlert?firestation=<firestation_number> 
 * pour envoyer tous les numéros de téléphone
 */

import java.util.List;

public class PhoneAlertDTO {
	
	public String address;
    public List<String> phones;
    
    //Constructeur
    public PhoneAlertDTO(String address, List<String> phones) {
        this.address = address;
        this.phones = phones;
    }

}
