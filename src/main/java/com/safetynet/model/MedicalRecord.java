package com.safetynet.model;

import java.util.List;

/*
 * Représente un dossier médical d'une personne.
 * 
 * Ce dossier contient le nom, la date de naissance,
 * la liste des médicaments pris et les allergies connues.
 */

public class MedicalRecord {
	
	public String firstName;
    public String lastName;
    public String birthdate;
    public List<String> medications;
    public List<String> allergies;
    
    //constructeur sans parametres
    public MedicalRecord() {}
    
    
    //Constructeur avec parametres
	public MedicalRecord(String firstName, String lastName, String birthdate, List<String> medications,
			List<String> allergies) {
		
		this.firstName = firstName;
		this.lastName = lastName;
		this.birthdate = birthdate;
		this.medications = medications;
		this.allergies = allergies;
	}


	//Getters et Setters
	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getBirthdate() {
		return birthdate;
	}


	public void setBirthdate(String birthdate) {
		this.birthdate = birthdate;
	}


	public List<String> getMedications() {
		return medications;
	}


	public void setMedications(List<String> medications) {
		this.medications = medications;
	}


	public List<String> getAllergies() {
		return allergies;
	}


	public void setAllergies(List<String> allergies) {
		this.allergies = allergies;
	}

}
