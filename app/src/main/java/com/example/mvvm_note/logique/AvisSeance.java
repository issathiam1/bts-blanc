package com.example.mvvm_note.logique;

// Décide si les séances sont maintenues ou annulées.
// Classe 100 % Java (aucun import Android) : elle peut être testée
// par un simple test unitaire, sans lancer l'application.
public class AvisSeance {

    public static final String MAINTENUE = "Maintenue";
    public static final String ANNULEE = "Annulée";

    // L'air est acceptable si l'indice est 1 (Bon) ou 2 (Correct).
    private static boolean airAcceptable(int aqi) {
        return aqi == 1 || aqi == 2;
    }

    // Séance sur terre : air acceptable ET au moins 5 °C.
    public static String avisTerre(int aqi, double temperature) {
        if (airAcceptable(aqi) && temperature >= 5.0) {
            return MAINTENUE;
        }
        return ANNULEE;
    }

    // Séance sur eau : air acceptable ET au moins 10 °C.
    public static String avisEau(int aqi, double temperature) {
        if (airAcceptable(aqi) && temperature >= 10.0) {
            return MAINTENUE;
        }
        return ANNULEE;
    }
}
