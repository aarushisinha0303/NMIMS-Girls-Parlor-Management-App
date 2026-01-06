package com.nmp.app;

import java.io.Serializable;

public class ServiceItem implements Serializable {
    private String name;
    private int price;

    // 🔹 Default constructor required for Firebase
    public ServiceItem() {
    }

    public ServiceItem(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) { // 🔹 Needed for Firebase
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) { // 🔹 Needed for Firebase
        this.price = price;
    }
}
