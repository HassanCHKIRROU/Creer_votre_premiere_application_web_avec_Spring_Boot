package com.safetynet.service;

import com.safetynet.model.FireStation;
import com.safetynet.model.MedicalRecord;
import com.safetynet.model.Person;
import com.sefetynet.repository.DataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/*
 * Classe de test unitaire pour SafetyNetServiceImpl
 */
class SafetyNetServiceImplTest {

	//Repository mocké  pour ne pas lire le vrai fichier JSON
    private DataRepository dataRepository;
    
    //Service à tester
    private SafetyNetServiceImpl service;
    

    //Exécuté avant chaque test pour préparer un environnement isolé
    @BeforeEach
    void setUp() {
        dataRepository = mock(DataRepository.class);
        service = new SafetyNetServiceImpl(dataRepository);

        when(dataRepository.getPersons()).thenReturn(List.of(
                new Person("John", "Boyd", "1509 Culver St", "Culver", "97451", "841-874-6512", "john@email.com")
        ));

        when(dataRepository.getFirestations()).thenReturn(List.of(
                new FireStation("1509 Culver St", "3")
        ));

        when(dataRepository.getMedicalrecords()).thenReturn(List.of(
                new MedicalRecord("John", "Boyd", "03/06/1984", List.of(), List.of())
        ));
    }

    
    //Teste la méthode getCoverageByStation du service
    @Test
    void testGetCoverageByStation() {
        var result = service.getCoverageByStation(3);
        assertThat(result.persons).hasSize(1);
    }

    
    //Teste la méthode getChildrenByAddress du service
    @Test
    void testGetChildrenByAddress() {
        var result = service.getChildrenByAddress("1509 Culver St");
        assertThat(result).isEmpty(); // John est adulte
    }
}
