package com.example.mvvm_note.data.model.airPollution;

import java.util.List;

// Racine du JSON renvoyé par GET /data/2.5/air_pollution :
// { "list": [ { "main": { "aqi": 2 }, "components": { "pm2_5": 5.6, ... } } ] }
public class AirPollution {

    private List<AirPollutionItem> list;

    public List<AirPollutionItem> getList() {
        return list;
    }
}
