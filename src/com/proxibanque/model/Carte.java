package com.proxibanque.model;

public class Carte {
    private String type;
    private boolean active = true;

    public Carte(String type) {
        this.type = type;
    }

    public String getType() { return type; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
