package com.example.mvvm_note.data.model.airPollution;

// Un élément de "list" : indice + concentrations.
// "main" n'a qu'un champ, on le garde en classe interne statique.
public class AirPollutionItem {

    public static class Main {
        private int aqi;   // indice de qualité de l'air : 1 à 5

        public int getAqi() {
            return aqi;
        }
    }

    private Main main;
    private AirPollutionComponents components;

    public Main getMain() {
        return main;
    }

    public AirPollutionComponents getComponents() {
        return components;
    }
}
