package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Alert {
    @JsonProperty
    public int timeFrame;

    public int getTimeFrame() {
        return timeFrame;
    }

    public void setTimeFrame(int timeFrame) {
        this.timeFrame = timeFrame;
    }

    public int getPercent() {
        return percent;
    }

    public void setPercent(int percent) {
        this.percent = percent;
    }

    @JsonProperty
    public int percent;
}
