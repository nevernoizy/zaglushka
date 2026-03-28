package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Info {
    @JsonProperty
    public String userID;

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public List<TickerData> getTickers() {
        return tickers;
    }

    public void setTickers(List<TickerData> tickers) {
        this.tickers = tickers;
    }

    @JsonProperty
    public List<TickerData> tickers;
}
