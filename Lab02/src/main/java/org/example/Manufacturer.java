package org.example;

public class Manufacturer {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manufacturer(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
