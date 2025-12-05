package org.example;

import java.util.*;

public class Functions {

    public static void printManufacturers(List<Manufacturer> previousManufacturers) {
        System.out.println("Previous manufacturers: ");

        for (int i = 0; i < previousManufacturers.size(); i++) {
            System.out.println(previousManufacturers.get(i));
        }
    }

    public static void printManufacturersAdapter(Main.Context context) {
        printManufacturers(context.previousManufacturers);
    }

    public static void changeManufacturer(Product product, Manufacturer manufacturer, List<Manufacturer> previousManufacturers) {
        if (product.getManufacturer() != null) {
            previousManufacturers.add(product.getManufacturer());
        }
        product.setManufacturer(manufacturer);
    }

    public static void changeManufacturerAdapter(Main.Context context, Manufacturer manufacturer) {
            changeManufacturer(context.product, manufacturer, context.previousManufacturers);
    }

    public static void changeProductName(Product product, String name) {
        product.setName(name);
    }

    public static void changeProductNameAdapter (Main.Context context, String name) {
        changeProductName(context.product, name);
    }

    public static void printProductName(Product product) {
        System.out.println("Product info:");
        System.out.println("Name: " + product.getName());
        System.out.println("Manufacturer: " + product.getManufacturer());
    }

    public static void printProductNameAdapter(Main.Context context) {
        printProductName(context.product);
    }

}


