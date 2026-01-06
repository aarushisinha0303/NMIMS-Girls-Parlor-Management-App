package com.nmp.app;

public class AppointmentHistoryItem {
    public String serviceName;
    public String date;
    public String time;

    public AppointmentHistoryItem() {} // Required for Firebase

    public AppointmentHistoryItem(String serviceName, String date, String time) {
        this.serviceName = serviceName;
        this.date = date;
        this.time = time;
    }

    public String getServiceName() { return serviceName; }
    public String getDate() { return date; }
    public String getTime() { return time; }

}
