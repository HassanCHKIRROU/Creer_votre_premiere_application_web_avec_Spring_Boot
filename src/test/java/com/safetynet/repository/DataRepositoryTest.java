package com.safetynet.repository;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.safetynet.model.Person;
import com.sefetynet.repository.DataRepository;


/*
 * Test unitaire “simple” du repository qui lit le fichier JSON
 */
public class DataRepositoryTest {
	
	//Instance du repository 
	private DataRepository dataRepository;

	
	//À chaque test, on recrée un repository (il relit data.json)
    @BeforeEach
    void setUp() {
        dataRepository = new DataRepository();
    }

    
    //Vérifie que la liste des personnes est bien chargée depuis data.json
    @Test
    void getPersons_shouldNotReturnNull() {
        List<Person> result = dataRepository.getPersons();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    
    //Vérifie que parmi les mappings caserne/adresse, on trouve une station "3"
    @Test
    void getFirestations_shouldContainStation3() {
        boolean containsStation3 = dataRepository.getFirestations().stream()
            .anyMatch(fs -> fs.station.equals("3"));
        assertTrue(containsStation3);
    }

}
