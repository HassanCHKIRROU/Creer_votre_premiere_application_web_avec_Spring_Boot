package com.safetynet.dto;

import java.util.List;

import com.safetynet.dto.PersonInfo;

/*Représente la réponse de l'endpoint "/firestation".
* Cet objet est renvoyé par l'URL :
* @code http://localhost:8080/firestation?stationNumber=<station_number>
**/

public class FireStationCoverageDTO {
	
	//Liste des personnes couvertes par la caserne
	public List<PersonInfo> persons;
    public int numberOfAdults;
    public int numberOfChildren;

    
    //Constructeur
    public FireStationCoverageDTO(List<PersonInfo> persons, int numberOfAdults, int numberOfChildren) {
        this.persons = persons;
        this.numberOfAdults = numberOfAdults;
        this.numberOfChildren = numberOfChildren;
    }


}
