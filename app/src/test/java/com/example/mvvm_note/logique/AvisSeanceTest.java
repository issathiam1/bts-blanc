package com.example.mvvm_note.logique;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

// Teste les règles d'annulation directement sur la JVM :
// gradlew test  (pas besoin de l'application ni d'un émulateur)
public class AvisSeanceTest {

    @Test
    public void tempsIdeaux_toutEstMaintenu() {
        assertEquals("Maintenue", AvisSeance.avisTerre(1, 20));
        assertEquals("Maintenue", AvisSeance.avisEau(1, 20));
    }

    @Test
    public void airCorrect_maisFroid() {
        // 6 °C : assez chaud pour la terre (>= 5), pas pour l'eau (>= 10)
        assertEquals("Maintenue", AvisSeance.avisTerre(2, 6));
        assertEquals("Annulée", AvisSeance.avisEau(2, 6));
    }

    @Test
    public void airModere_toutEstAnnule() {
        // aqi = 3 (Modéré) : l'air n'est plus acceptable
        assertEquals("Annulée", AvisSeance.avisTerre(3, 20));
        assertEquals("Annulée", AvisSeance.avisEau(3, 20));
    }

    @Test
    public void gel_toutEstAnnule() {
        // 3 °C : en dessous des deux seuils
        assertEquals("Annulée", AvisSeance.avisTerre(1, 3));
        assertEquals("Annulée", AvisSeance.avisEau(1, 3));
    }
}
