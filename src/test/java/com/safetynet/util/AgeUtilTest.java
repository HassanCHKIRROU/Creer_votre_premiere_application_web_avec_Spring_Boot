package com.safetynet.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.sefetynet.util.AgeUtil;


/*
 * Classe de test unitaire pour la classe AgeUtil
 */
public class AgeUtilTest {
	
	
	//Teste que la méthode getAge renvoie un âge correct
	@Test
    void getAge_shouldReturnCorrectAge() {
        int age = AgeUtil.getAge("03/06/1984");
        assertTrue(age > 30); // Adaptez selon l'année courante
    }
	
	
	//Teste que la méthode lève une exception si la date est invalide
	@Test
    void invalidDate_shouldThrowException() {
        assertThrows(RuntimeException.class, () -> {
            AgeUtil.getAge("31/02/2020"); // date impossible
        });
    }

}
