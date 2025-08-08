package com.sefetynet.repository;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.model.FireStation;
import com.safetynet.model.MedicalRecord;
import com.safetynet.model.Person;


/*
 * La classe qui gére l'accès aux données
 */
@Repository
public class DataRepository {
	
	private List<Person> persons;
    private List<FireStation> firestations;
    private List<MedicalRecord> medicalrecords;

    
    //Constructeur
    public DataRepository() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getClassLoader().getResourceAsStream("data.json");
            Map<?, ?> dataMap = mapper.readValue(is, Map.class);
            persons = mapper.convertValue(dataMap.get("persons"), mapper.getTypeFactory().constructCollectionType
            		(List.class, Person.class));
            firestations = mapper.convertValue(dataMap.get("firestations"), mapper.getTypeFactory().constructCollectionType
            		(List.class, FireStation.class));
            medicalrecords = mapper.convertValue(dataMap.get("medicalrecords"), mapper.getTypeFactory().constructCollectionType
            		(List.class, MedicalRecord.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    

    //Getters
    public List<Person> getPersons() {
        return persons;
    }

    public List<FireStation> getFirestations() {
        return firestations;
    }

    public List<MedicalRecord> getMedicalrecords() {
        return medicalrecords;
    }
    
    
     // Méthode privée qui réécrit complètement le fichier JSON
    private synchronized void saveDataToFile() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> data = new HashMap<>();
        data.put("persons", persons);
        data.put("firestations", firestations);
        data.put("medicalrecords", medicalrecords);
        
        // Chemin du fichier data.json 
        File file = new File("src/main/resources/data.json");
        mapper.writeValue(file, data);
    }
    
    
    // Sauvegarde la liste des personnes et met à jour le fichier data.json
    public synchronized void savePersons(List<Person> updatedPersons) throws IOException {
        this.persons = updatedPersons;
        saveDataToFile();
    }
    
    
    //Sauvegarde les casernes de pompiers dans le fichier JSON
    public synchronized void saveFireStations(List<FireStation> updatedFireStations) throws IOException {
        this.firestations = updatedFireStations;
        saveDataToFile();
    }
    
    
    //Sauvegarde les dossiers médicaux dans le fichier JSON
    public synchronized void saveMedicalRecords(List<MedicalRecord> updatedMedicalRecords) throws IOException {
        this.medicalrecords = updatedMedicalRecords;
        saveDataToFile();
    }
    

}
