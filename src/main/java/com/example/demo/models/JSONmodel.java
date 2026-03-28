package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class JSONmodel {
    @JsonProperty
    public Info info;
    @JsonProperty
    public AddData add;    // данные для добавления
    @JsonProperty
    public DeleteData delete; // данные для удаления
    @JsonProperty
    public String uuid;
    @JsonProperty
    public String lastUpdate;

    public Info getInfo() {
        return info;
    }

    public void setInfo(Info info) {
        this.info = info;
    }

    public AddData getAdd() {
        return add;
    }

    public void setAdd(AddData add) {
        this.add = add;
    }

    public DeleteData getDelete() {
        return delete;
    }

    public void setDelete(DeleteData delete) {
        this.delete = delete;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}

