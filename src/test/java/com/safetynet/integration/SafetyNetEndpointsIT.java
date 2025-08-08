package com.safetynet.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import com.safetynet.model.Person;

import static org.assertj.core.api.Assertions.assertThat;


/*
 * Classe de test d’intégration qui vérifie le comportement réel des endpoints
 * Elle teste l’application en conditions proches de la production
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SafetyNetEndpointsIT {

    @Autowired
    private TestRestTemplate restTemplate;

    // teste GET /firestation?stationNumber=<station_number>
    @Test
    void testFirestationEndpoint() {
        var response = restTemplate.getForEntity("/firestation?stationNumber=3", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("adultCount", "childCount");
    }

    
    // teste GET /childAlert?address=<address>
    @Test
    void testChildAlertEndpoint() {
        var response = restTemplate.getForEntity("/childAlert?address=1509 Culver St", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("children");
    }

    
    // teste GET /phoneAlert?firestation=<firestation_number>
    @Test
    void testPhoneAlertEndpoint() {
        var response = restTemplate.getForEntity("/phoneAlert?firestation=3", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("phones");
    }

    
    //teste GET /fire?address=<address>
    @Test
    void testFireEndpoint() {
        var response = restTemplate.getForEntity("/fire?address=1509 Culver St", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("stationNumber", "persons");
    }

    
    //teste GET /flood/stations?stations=<a list of station_numbers>
    @Test
    void testFloodEndpoint() {
        var response = restTemplate.getForEntity("/flood/stations?stations=3", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("households");
    }

    
    
    //teste GET /personInfo?lastName=<lastName>
    @Test
    void testPersonInfoEndpoint() {
        var response = restTemplate.getForEntity("/personInfo?lastName=Boyd", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("lastName", "age");
    }

    
    
    // teste GET /communityEmail?city=<city>
    @Test
    void testCommunityEmailEndpoint() {
        var response = restTemplate.getForEntity("/communityEmail?city=Culver", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("emails");
    }
    
    
    // verifie le senario complet
    @Test
    void testFullScenario() {
        // Ajouter une personne
        var person = new Person("Alice", "Smith", "456 Oak St", "Culver", "97451", "123-456-7890", "alice@email.com");
        var postResponse = restTemplate.postForEntity("/person", person, String.class);
        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        // Vérifier qu'elle apparaît dans /personInfo
        var getResponse = restTemplate.getForEntity("/personInfo?lastName=Smith", String.class);
        assertThat(getResponse.getBody()).contains("Alice");

        //  Supprimer la personne
        restTemplate.delete("/person?firstName=Alice&lastName=Smith");
    }

}

