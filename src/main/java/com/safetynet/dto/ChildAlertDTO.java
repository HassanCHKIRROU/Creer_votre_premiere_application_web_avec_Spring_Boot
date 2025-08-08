package com.safetynet.dto;

import java.util.List;
/*
 * /**
 * Représente les informations d'un enfant pour l'alerte "childAlert".
 * Cet objet est renvoyé par l'endpoint :
 * @code http://localhost:8080/childAlert?address=<address>
 */
public class ChildAlertDTO {
	
	public String firstName;
    public String lastName;
    public int age;
    // Liste des autres membres du foyer 
    public List<HouseholdMemberDTO> householdMembers;
    
    
    //Constructeur pour créer un objet ChildAlertDTO.
	public ChildAlertDTO(String firstName, String lastName, int age, List<HouseholdMemberDTO> householdMembers) {
		
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.householdMembers = householdMembers;
	}

    

}
