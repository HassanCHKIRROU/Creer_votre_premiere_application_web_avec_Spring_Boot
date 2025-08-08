package com.safetynet.dto;

import java.util.List;

/*Représente les informations médicales d'une personne.
 * Cette classe est utilisée dans certaines réponses d'API (comme /fire et /flood/stations) pour donner des détails
 * sur la personne, y compris ses informations de contact et ses données médicales.
 */

public class PersonMedicalInfo {
	
	public String firstName;
    public String lastName;
    public String phone;
    public int age;
    public List<String> medications;
    public List<String> allergies;
    
    //Constructeur
    public PersonMedicalInfo(String firstName, String lastName, String phone, 
                           int age, List<String> medications, List<String> allergies) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.age = age;
        this.medications = medications;
        this.allergies = allergies;
    }

}
