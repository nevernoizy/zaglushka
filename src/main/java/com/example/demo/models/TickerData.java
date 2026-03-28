package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class TickerData {
    @JsonProperty
    public String ticker;
    @JsonProperty
    public List<Alert> alerts;

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public List<Alert> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<Alert> alerts) {
        this.alerts = alerts;
    }
}
