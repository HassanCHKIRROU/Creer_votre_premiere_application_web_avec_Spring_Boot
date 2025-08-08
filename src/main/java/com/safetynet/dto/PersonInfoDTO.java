package com.safetynet.dto;

import java.util.List;

/*Représente les informations détaillées d'une personne.
 * Cette classe est utilisée pour la réponse de l'endpoint:
 * @Code:http://localhost:8080/personInfolastName=<lastName>
 */

public class PersonInfoDTO {
	
	//Vriables qui presentent les informations de la personne
	public String firstName;
    public String lastName;
    public String address;
    public String email;
    public int age;
    public List<String> medications;
    public List<String> allergies;
    
    //Constructeur
    public PersonInfoDTO(String firstName, String lastName, String address, 
                        String email, int age, List<String> medications, 
                        List<String> allergies) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.email = email;
        this.age = age;
        this.medications = medications;
        this.allergies = allergies;
    }

}
