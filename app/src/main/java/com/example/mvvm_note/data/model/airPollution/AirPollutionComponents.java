package com.example.mvvm_note.data.model.airPollution;

import com.squareup.moshi.Json;

// Concentrations des polluants, toujours en µg/m³.
// Le JSON s'appelle "pm2_5" : @Json obligatoire pour le champ Java pm25.
public class AirPollutionComponents {

    @Json(name = "pm2_5")
    private double pm25;   // particules fines PM2,5

    public double getPm25() {
        return pm25;
    }
}
