package com.nmp.app;

import java.util.List;

public class Appointment {

    private String userName;
    private String date;
    private String time;
    private List<String> services;
    private double totalPrice;

    public Appointment() {
        // Required for Firebase
    }

    public Appointment(String userName, String date, String time, List<String> services, double totalPrice) {
        this.userName = userName;
        this.date = date;
        this.time = time;
        this.services = services;
        this.totalPrice = totalPrice;
    }

    public String getUserName() {
        return userName;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public List<String> getServices() {
        return services;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
