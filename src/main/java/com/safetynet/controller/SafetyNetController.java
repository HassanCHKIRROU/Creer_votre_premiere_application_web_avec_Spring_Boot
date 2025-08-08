package com.safetynet.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.safetynet.dto.ChildAlertDTO;
import com.safetynet.dto.FireResponseDTO;
import com.safetynet.dto.FireStationCoverageDTO;
import com.safetynet.dto.FloodResponseDTO;
import com.safetynet.dto.PersonInfoDTO;
import com.safetynet.dto.PhoneAlertDTO;
import com.safetynet.service.SafetyNetService;

/*
 * Contrôleur principal qui gère les différents endpoints de l'application SafetyNet.
 * Ces endpoints fournissent des informations liées aux personnes, aux casernes de pompiers,
 * aux numéros de téléphone, aux alertes enfants, aux emails..
*/
@RestController
public class SafetyNetController {

  
    //Service contenant toute la logique métier.
    private final SafetyNetService service;

 
     // Constructeur qui injecte le service SafetyNet.
     public SafetyNetController(SafetyNetService service) {
        this.service = service;
    }

     
    /*
     * Retourne la liste des personnes couvertes par une caserne.(2)
     * URL:/firestation?stationNumber=2
     */
    @GetMapping("/firestation")
    public FireStationCoverageDTO getCoverage(@RequestParam int stationNumber) {
        return service.getCoverageByStation(stationNumber);
    }

    
    
    /*
     * Retourne la liste des enfants vivant à une adresse donnée.(1509 Culver St)
     * @return liste d'objets contenant les infos des enfants et de leurs familles
     * URL :/childAlert?address=1509 Culver St
     */
    @GetMapping("/childAlert")
    public List<ChildAlertDTO> getChildAlert(@RequestParam String address) {
        return service.getChildrenByAddress(address);
    }

    
    
    /*
     * Retourne les numéros de téléphone des habitants couverts par une caserne.(3)
     * URL :/phoneAlert?firestation=3
     */
    @GetMapping("/phoneAlert")
    public List<PhoneAlertDTO> getPhoneAlert(@RequestParam int firestation) {
        return service.getPhoneAlertByFireStation(firestation);
    }

    
    
    /*
     * Retourne les personnes vivant à une adresse ainsi que la caserne qui les couvre.(1509 Culver St)
     * URL : /fire?address=1509 Culver St
     */
    @GetMapping("/fire")
    public FireResponseDTO getFireInfo(@RequestParam String address) {
        return service.getPersonsAndFireStationByAddress(address);
    }

    
    
    /*
     * Retourne les foyers desservis par plusieurs casernes.(1,2)
     * URL :/flood/stations?stations=1,2
     */
    @GetMapping("/flood/stations")
    public List<FloodResponseDTO> getFloodInfo(
            @RequestParam List<Integer> stations) {
        return service.getHouseholdsByStations(stations);
    }

    
    
    /*
     * Retourne les informations détaillées d'une personne par son nom.(Boyd)
     * URL :/personInfo?lastName=Boyd
     */
    @GetMapping("/personInfo")
    public List<PersonInfoDTO> getPersonInfo(@RequestParam String lastName) {
        return service.getPersonInfoByName(lastName);
    }
    
    

    /*
     * Retourne tous les emails des habitants d'une ville.(Culver)
     * URL :/communityEmail?city=Culver
     */
    @GetMapping("/communityEmail")
    public List<String> getCommunityEmails(@RequestParam String city) {
        return service.getEmailsByCity(city);
    }
}
