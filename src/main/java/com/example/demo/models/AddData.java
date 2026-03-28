package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AddData {
    @JsonProperty
    public String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTimeFrame() {
        return timeFrame;
    }

    public void setTimeFrame(Integer timeFrame) {
        this.timeFrame = timeFrame;
    }

    public Integer getPercent() {
        return percent;
    }

    public void setPercent(Integer percent) {
        this.percent = percent;
    }

    @JsonProperty
    public Integer timeFrame;
    @JsonProperty
    public Integer percent;
}
