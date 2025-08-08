package com.sefetynet.util;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;


/*
 * Classe utilitaire pour calculer l'age à partir d'une date de naissance
 */
public class AgeUtil {
	
	
	// Méthode statique : on peut l’appeler sans créer un objet AgeUtil
	public static int getAge(String birthdate) {
		
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate birthDate = LocalDate.parse(birthdate, formatter);
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

}
