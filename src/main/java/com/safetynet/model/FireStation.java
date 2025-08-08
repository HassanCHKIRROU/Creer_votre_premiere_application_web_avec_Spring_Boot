package com.safetynet.model;

/*Représente le lien entre une adresse et un numéro de caserne de pompiers.
 * 
 * Cette classe est utilisée pour stocker et manipuler les données
 * concernant quelle caserne couvre quelle adresse.
 */

public class FireStation {
	
	public String address;
    public String station;
    
    //Constructeur sans parametres
    public FireStation() {}
    
    //Constructeur avec parametres
	public FireStation(String address, String station) {
		
		this.address = address;
		this.station = station;
	}


	//Getters et setters
	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getStation() {
		return station;
	}


	public void setStation(String station) {
		this.station = station;
	}
    

}
