package com.safetynet.dto;

/*
 * Représente les informations de base d'une personne.
 */

public class PersonInfo {
	
	public String firstName;
    public String lastName;
    public String address;
    public String phone;
    
    //Constructeur
    public PersonInfo(String firstName, String lastName, String address, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
    }
    
    


}
