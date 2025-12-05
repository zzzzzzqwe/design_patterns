package org.example;

public class Product {
    private String name;
    private Manufacturer manufacturer;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

//    public Product(String name, Manufacturer manufacturer) {
//        this.name = name;
//        this.manufacturer = manufacturer;
//    }

    @Override
    public String toString() {
        return "Product: {" +
                "name=" + name +  ", manufacturer=" + manufacturer +
                '}';
    }
}

