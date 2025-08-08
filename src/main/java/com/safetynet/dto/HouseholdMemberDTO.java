package com.safetynet.dto;

/*
 * Représente un membre d'un foyer (household member) avec ses informations de base.
 */

public class HouseholdMemberDTO {
	
	
	    public String firstName;
	    public String lastName;
	    public String phone;

	    //Constructeur
	    public HouseholdMemberDTO(String firstName, String lastName, String phone) {
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.phone = phone;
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

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}
	    
	    

}
