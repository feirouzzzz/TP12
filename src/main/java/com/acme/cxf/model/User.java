package com.acme.cxf.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "User")
public class User {

    private String userId;
    private String username;
    private int years;

    // Constructeur vide requis par JAXB
    public User() {
    }

    public User(String userId, String username, int years) {
        this.userId = userId;
        this.username = username;
        this.years = years;
    }

    @XmlElement(name = "id")
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @XmlElement(name = "name")
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @XmlElement(name = "age")
    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }
}
