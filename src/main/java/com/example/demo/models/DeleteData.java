package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DeleteData {
    @JsonProperty
    public String tickerName;
    @JsonProperty
    public Integer alertIndex;

    public String getTickerName() {
        return tickerName;
    }

    public void setTickerName(String tickerName) {
        this.tickerName = tickerName;
    }

    public Integer getAlertIndex() {
        return alertIndex;
    }

    public void setAlertIndex(Integer alertIndex) {
        this.alertIndex = alertIndex;
    }
}
