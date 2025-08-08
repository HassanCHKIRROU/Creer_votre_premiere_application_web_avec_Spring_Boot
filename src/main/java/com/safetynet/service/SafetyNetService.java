package com.safetynet.service;

import java.io.IOException;
import java.util.List;

import com.safetynet.dto.ChildAlertDTO;
import com.safetynet.dto.FireResponseDTO;
import com.safetynet.dto.FireStationCoverageDTO;
import com.safetynet.dto.FloodResponseDTO;
import com.safetynet.dto.PersonInfoDTO;
import com.safetynet.dto.PhoneAlertDTO;
import com.safetynet.model.FireStation;
import com.safetynet.model.MedicalRecord;
import com.safetynet.model.Person;


/*
 * Interface qui définit les fonctionnalités principales de l'application SafetyNet.
 */

public interface SafetyNetService {
	
	/*
	 * Récupère la liste des personnes couvertes par une caserne donnée.
	 * http://localhost:8080/firestation?stationNumber=<station_number>
	 */
	FireStationCoverageDTO getCoverageByStation(int stationNumber);
	
	
	/*
	 * Récupère la liste des enfants vivant à une adresse donnée, avec les autres membres du foyer.
	 * http://localhost:8080/childAlert?address=<address>
	 */
	List<ChildAlertDTO> getChildrenByAddress(String address);
	 
	 
	/*
	 * Récupère les numéros de téléphone des habitants couverts par une caserne.
	 * http://localhost:8080/phoneAlert?firestation=<firestation_number>
	 */
	 List<PhoneAlertDTO> getPhoneAlertByFireStation(int stationNumber); 
	 
	 
	 /*
	  * Récupère les informations des personnes et le numéro de la caserne  en cas d'incendie à une adresse donnée.
	  * http://localhost:8080/fire?address=<address>
	  */
	 FireResponseDTO getPersonsAndFireStationByAddress(String address);
	 
	 
	 /*
	  * Récupère les foyers et leurs habitants pour plusieurs casernes
	  * http://localhost:8080/flood/stations?stations=<a list of station_numbers>
	  */
	 List<FloodResponseDTO> getHouseholdsByStations(List<Integer> stationNumbers);
	 
	
	 /*
	  * Récupère les informations détaillées sur les personnes ayant un certain nom.
	  * http://localhost:8080/personInfolastName=<lastName>
	  */
	 List<PersonInfoDTO> getPersonInfoByName(String lastName);
	 
	 
	 /*
	  * Récupère toutes les adresses email des habitants d'une ville.
	  * http://localhost:8080/communityEmail?city=<city>
	  */
	 List<String> getEmailsByCity(String city);
	 
	 
	 /*
	  * Gestion des personnes
	  * http://localhost:8080/person
	  */
	 Person addPerson(Person person) throws IOException;
	    Person updatePerson(String firstName, String lastName, Person person) throws IOException;
	    void deletePerson(String firstName, String lastName) throws IOException;
	    
	 
	   /*
	    *Gestion des casernes 
	    *http://localhost:8080/firestation 
	    */
	 FireStation addFireStation(FireStation fireStation) throws IOException;
	    FireStation updateFireStation(String address, FireStation fireStation) throws IOException;
	    void deleteFireStation(String address, Integer station) throws IOException;   
	    
	  
	    /*
	     * Gestion des dossiers médicaux
	     * http://localhost:8080/medicalRecord
	     */
	 MedicalRecord addMedicalRecord(MedicalRecord medicalRecord) throws IOException;
	    MedicalRecord updateMedicalRecord(String firstName, String lastName, MedicalRecord medicalRecord) throws IOException;
	    void deleteMedicalRecord(String firstName, String lastName) throws IOException;   

}
