package com.safetynet.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.safetynet.dto.ChildAlertDTO;
import com.safetynet.dto.FireResponseDTO;
import com.safetynet.dto.FireStationCoverageDTO;
import com.safetynet.dto.FloodResponseDTO;
import com.safetynet.dto.HouseholdMemberDTO;
import com.safetynet.dto.PersonInfo;
import com.safetynet.dto.PersonInfoDTO;
import com.safetynet.dto.PersonMedicalInfo;
import com.safetynet.dto.PhoneAlertDTO;
import com.safetynet.model.FireStation;
import com.safetynet.model.MedicalRecord;
import com.safetynet.model.Person;
import com.sefetynet.repository.DataRepository;
import com.sefetynet.util.AgeUtil;

/*
 *Implémentation de l'interface SafetyNetService. 
 * Cette classe gère :
 * - Les requêtes pour les alertes (incendie, inondation, enfants…)
 * - Les opérations CRUD sur les entités Person, FireStation, MedicalRecord
 */

@Service
public class SafetyNetServiceImpl implements SafetyNetService {

	//Accès aux données depuis le fichier JSON via DataRepository 
    private final DataRepository repository;

    //Injection de DataRepository par le constructeur
    public SafetyNetServiceImpl(DataRepository repository) {
        this.repository = repository;
    }

    
    /*
     * Récupère la liste des personnes couvertes par une caserne et compte le nombre d’adultes et d’enfants.
     *@Url: http://localhost:8080/firestation?stationNumber=<station_number>
     */
    @Override
    public FireStationCoverageDTO getCoverageByStation(int stationNumber) {
        List<PersonInfo> result = new ArrayList<>();
        int adults = 0;
        int children = 0;

        //  Récupérer les adresses couvertes par la station
        List<String> addresses = new ArrayList<>();
        for (FireStation fs : repository.getFirestations()) {
            if (String.valueOf(stationNumber).equals(fs.station)) {
                addresses.add(fs.address);
            }
        }

        //  Parcourir les personnes à ces adresses
        for (Person p : repository.getPersons()) {
            if (addresses.contains(p.address)) {
                result.add(new PersonInfo(p.firstName, p.lastName, p.address, p.phone));
                // calcul âge
                for (MedicalRecord m : repository.getMedicalrecords()) {
                    if (m.firstName.equals(p.firstName) && m.lastName.equals(p.lastName)) {
                        int age = AgeUtil.getAge(m.birthdate);
                        if (age <= 18) children++;
                        else adults++;
                    }
                }
            }
        }

        return new FireStationCoverageDTO(result, adults, children);
    }
    
    
    
     /*
      * Récupère la liste des enfants d’une adresse donnée et les autres membres du foyer.
      * @Url: http://localhost:8080/childAlert?address=<address>
      */
    @Override
    public List<ChildAlertDTO> getChildrenByAddress(String address) {
        List<ChildAlertDTO> result = new ArrayList<>();

        List<Person> personsAtAddress = repository.getPersons().stream()
                .filter(p -> p.address.equals(address))
                .collect(Collectors.toList());

        for (Person person : personsAtAddress) {
            for (MedicalRecord medicalRecord : repository.getMedicalrecords()) {
                if (medicalRecord.firstName.equals(person.firstName)
                        && medicalRecord.lastName.equals(person.lastName)) {

                    int age = AgeUtil.getAge(medicalRecord.birthdate);
                    if (age <= 18) {
                        List<HouseholdMemberDTO> householdMembers = personsAtAddress.stream()
                                .filter(p -> !(p.firstName.equals(person.firstName)
                                        && p.lastName.equals(person.lastName)))
                                .map(p -> new HouseholdMemberDTO(p.firstName, p.lastName, p.phone))
                                .collect(Collectors.toList());

                        result.add(new ChildAlertDTO(
                                person.firstName,
                                person.lastName,
                                age,
                                householdMembers
                        ));
                    }
                    break;
                }
            }
        }
        return result;
    }
    
    
    /*
     * Récupère les numéros de téléphone des habitants couverts par une caserne donnée.
     * @Url: http://localhost:8080/phoneAlert?firestation=<firestation_number>
     */
    @Override
    public List<PhoneAlertDTO> getPhoneAlertByFireStation(int stationNumber) {
        List<PhoneAlertDTO> result = new ArrayList<>();

        // Adresses couvertes par la station
        List<String> addresses = repository.getFirestations().stream()
                .filter(fs -> String.valueOf(stationNumber).equals(fs.station))
                .map(fs -> fs.address)
                .collect(Collectors.toList());

        //  Pour chaque adresse, lister les téléphones
        for (String address : addresses) {
            List<String> phones = repository.getPersons().stream()
                    .filter(p -> p.address.equals(address))
                    .map(p -> p.phone)
                    .distinct()
                    .collect(Collectors.toList());

            if (!phones.isEmpty()) {
                result.add(new PhoneAlertDTO(address, phones));
            }
        }

        return result;
    }
    
    
    
    /*
     * Récupère les personnes et le numéro de la caserne en cas d’incendie à une adresse donnée
     *@Url: http://localhost:8080/fire?address=<address>
     */
    @Override
    public FireResponseDTO getPersonsAndFireStationByAddress(String address) {
        //  Station pour l'adresse
        String stationNumber = repository.getFirestations().stream()
                .filter(fs -> fs.address.equals(address))
                .map(fs -> fs.station)
                .findFirst()
                .orElse("");

        // Personnes à l'adresse + dossier médical
        List<PersonMedicalInfo> personsInfo = repository.getPersons().stream()
                .filter(p -> p.address.equals(address))
                .map(p -> {
                    MedicalRecord medicalRecord = repository.getMedicalrecords().stream()
                            .filter(mr -> mr.firstName.equals(p.firstName)
                                    && mr.lastName.equals(p.lastName))
                            .findFirst()
                            .orElse(null);

                    int age = (medicalRecord != null) ? AgeUtil.getAge(medicalRecord.birthdate) : 0;

                    return new PersonMedicalInfo(
                            p.firstName,
                            p.lastName,
                            p.phone,
                            age,
                            (medicalRecord != null) ? medicalRecord.medications : new ArrayList<>(),
                            (medicalRecord != null) ? medicalRecord.allergies : new ArrayList<>()
                    );
                })
                .collect(Collectors.toList());

        return new FireResponseDTO(stationNumber, personsInfo);
    }
    
    
    
    /*
     * Récupère les foyers (habitants + infos médicales) pour plusieurs casernes (scénario inondation).
     * @Url: http://localhost:8080/flood/stations?stations=<a list of station_numbers>
     */ 
    @Override
    public List<FloodResponseDTO> getHouseholdsByStations(List<Integer> stationNumbers) {
        List<FloodResponseDTO> result = new ArrayList<>();

        //  Adresses couvertes par les stations
        Map<String, String> addressToStationMap = new HashMap<>();
        for (FireStation fs : repository.getFirestations()) {
            if (stationNumbers.contains(Integer.parseInt(fs.station))) {
                addressToStationMap.put(fs.address, fs.station);
            }
        }

        // Grouper personnes par adresse (uniquement adresses couvertes)
        Map<String, List<Person>> personsByAddress = repository.getPersons().stream()
                .filter(p -> addressToStationMap.containsKey(p.address))
                .collect(Collectors.groupingBy(p -> p.address));

        // Construire la réponse
        for (Map.Entry<String, List<Person>> entry : personsByAddress.entrySet()) {
            String addr = entry.getKey();
            String station = addressToStationMap.get(addr);

            List<PersonMedicalInfo> householdMembers = entry.getValue().stream()
                    .map(p -> {
                        MedicalRecord mr = repository.getMedicalrecords().stream()
                                .filter(m -> m.firstName.equals(p.firstName)
                                        && m.lastName.equals(p.lastName))
                                .findFirst()
                                .orElse(new MedicalRecord());
                        return new PersonMedicalInfo(
                                p.firstName,
                                p.lastName,
                                p.phone,
                                AgeUtil.getAge(mr.birthdate),
                                mr.medications,
                                mr.allergies
                        );
                    })
                    .collect(Collectors.toList());

            result.add(new FloodResponseDTO(addr, station, householdMembers));
        }

        return result;
    }
    
    
    
    /*
     * Récupère les informations détaillées pour toutes les personnes ayant un nom donné.
     * @Url: http://localhost:8080/personInfo?lastName=<lastName>
     */
    @Override
    public List<PersonInfoDTO> getPersonInfoByName(String lastName) {
        List<PersonInfoDTO> result = new ArrayList<>();

        List<Person> persons = repository.getPersons().stream()
                .filter(p -> p.lastName.equalsIgnoreCase(lastName))
                .collect(Collectors.toList());

        for (Person person : persons) {
            MedicalRecord medicalRecord = repository.getMedicalrecords().stream()
                    .filter(mr -> mr.firstName.equals(person.firstName)
                            && mr.lastName.equals(person.lastName))
                    .findFirst()
                    .orElse(new MedicalRecord());

            int age = AgeUtil.getAge(medicalRecord.birthdate);

            result.add(new PersonInfoDTO(
                    person.firstName,
                    person.lastName,
                    person.address,
                    person.email,
                    age,
                    medicalRecord.medications,
                    medicalRecord.allergies
            ));
        }

        return result;
    }
    
    
    
    /*
     *  Récupère les emails uniques de tous les habitants d’une ville donnée.
     *  Url: http://localhost:8080/communityEmail?city=<city>
     */
    @Override
    public List<String> getEmailsByCity(String city) {
        return repository.getPersons().stream()
                .filter(p -> p.city.equalsIgnoreCase(city))
                .map(p -> p.email)
                .distinct()
                .collect(Collectors.toList());
    }

    
    
    /*
     * Operations CRUD pour Person
     * @Url: http://localhost:8080/person
     */
    //Ajouter une personne
    @Override
     public Person addPerson(Person person) throws IOException {
        List<Person> persons = repository.getPersons();

        boolean exists = persons.stream()
                .anyMatch(p -> p.firstName.equalsIgnoreCase(person.firstName)
                        && p.lastName.equalsIgnoreCase(person.lastName));

        if (exists) {
            throw new IllegalArgumentException("Cette personne existe déjà");
        }

        persons.add(person);
        repository.savePersons(persons);
        return person;
    }
    
    
   //Mettre à jour une personne
    @Override
    public Person updatePerson(String firstName, String lastName, Person updatedPerson) throws IOException {
        List<Person> persons = repository.getPersons();

        for (Person person : persons) {
            if (person.firstName.equalsIgnoreCase(firstName)
                    && person.lastName.equalsIgnoreCase(lastName)) {

                person.address = updatedPerson.address;
                person.city = updatedPerson.city;
                person.zip = updatedPerson.zip;
                person.phone = updatedPerson.phone;
                person.email = updatedPerson.email;

                repository.savePersons(persons);
                return person;
            }
        }
        throw new IllegalArgumentException("Personne non trouvée");
    }
    
    
    //Supprimer une personne
    @Override
    public void deletePerson(String firstName, String lastName) throws IOException {
        List<Person> persons = repository.getPersons();

        boolean removed = persons.removeIf(p ->
                p.firstName.equalsIgnoreCase(firstName)
                        && p.lastName.equalsIgnoreCase(lastName));

        if (!removed) {
            throw new IllegalArgumentException("Personne non trouvée");
        }

        repository.savePersons(persons);
    }
    
    

     /*
     * Operations CRUD pour Firestation
     * @Url: http://localhost:8080/firestation
     */
    //Ajouter une firestation
    @Override
    public FireStation addFireStation(FireStation fireStation) throws IOException {
        List<FireStation> fireStations = repository.getFirestations();

        boolean exists = fireStations.stream()
                .anyMatch(fs -> fs.address.equalsIgnoreCase(fireStation.address));

        if (exists) {
            throw new IllegalArgumentException("Un mapping existe déjà pour cette adresse");
        }

        fireStations.add(fireStation);
        repository.saveFireStations(fireStations);
        return fireStation;
    }

    
    //Mettre à jour une firestation
    @Override
    public FireStation updateFireStation(String address, FireStation updatedFireStation) throws IOException {
        List<FireStation> fireStations = repository.getFirestations();

        for (FireStation fireStation : fireStations) {
            if (fireStation.address.equalsIgnoreCase(address)) {
                fireStation.station = updatedFireStation.station;
                repository.saveFireStations(fireStations);
                return fireStation;
            }
        }
        throw new IllegalArgumentException("Aucun mapping trouvé pour cette adresse");
    }
    
    
    
    //Supprimer une firestation
    @Override
    public void deleteFireStation(String address, Integer station) throws IOException {
        List<FireStation> fireStations = repository.getFirestations();

        boolean removed;
        if (address != null) {
            removed = fireStations.removeIf(fs -> fs.address.equalsIgnoreCase(address));
        } else if (station != null) {
            removed = fireStations.removeIf(fs -> fs.station.equals(String.valueOf(station)));
        } else {
            throw new IllegalArgumentException("Spécifiez soit une adresse, soit un numéro de station");
        }

        if (!removed) {
            throw new IllegalArgumentException("Aucun mapping trouvé");
        }

        repository.saveFireStations(fireStations);
    }

    
    
    
    /*
     *  /*
     * Operations CRUD pour un dossier medical
     * @Url: http://localhost:8080/medicalRecord
     */
    //Ajouter une dossier medical
     @Override
    public MedicalRecord addMedicalRecord(MedicalRecord medicalRecord) throws IOException {
        List<MedicalRecord> medicalRecords = repository.getMedicalrecords();

        boolean exists = medicalRecords.stream()
                .anyMatch(mr -> mr.firstName.equalsIgnoreCase(medicalRecord.firstName)
                        && mr.lastName.equalsIgnoreCase(medicalRecord.lastName));

        if (exists) {
            throw new IllegalArgumentException("Un dossier médical existe déjà pour cette personne");
        }

        medicalRecords.add(medicalRecord);
        repository.saveMedicalRecords(medicalRecords);
        return medicalRecord;
    }

     
     //Mettre à jour un dossier medical
    @Override
    public MedicalRecord updateMedicalRecord(String firstName, String lastName, MedicalRecord updatedRecord) throws IOException {
        List<MedicalRecord> medicalRecords = repository.getMedicalrecords();

        for (MedicalRecord record : medicalRecords) {
            if (record.firstName.equalsIgnoreCase(firstName)
                    && record.lastName.equalsIgnoreCase(lastName)) {

                record.birthdate = updatedRecord.birthdate;
                record.medications = updatedRecord.medications;
                record.allergies = updatedRecord.allergies;

                repository.saveMedicalRecords(medicalRecords);
                return record;
            }
        }
        throw new IllegalArgumentException("Dossier médical non trouvé");
    }

    
    //Supprime un dossier medical
    @Override
    public void deleteMedicalRecord(String firstName, String lastName) throws IOException {
        List<MedicalRecord> medicalRecords = repository.getMedicalrecords();

        boolean removed = medicalRecords.removeIf(mr ->
                mr.firstName.equalsIgnoreCase(firstName)
                        && mr.lastName.equalsIgnoreCase(lastName));

        if (!removed) {
            throw new IllegalArgumentException("Dossier médical non trouvé");
        }

        repository.saveMedicalRecords(medicalRecords);
    }
}
