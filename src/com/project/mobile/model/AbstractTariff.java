package com.project.mobile.model;

import java.io.Serializable;
public abstract class AbstractTariff implements Serializable, Comparable<AbstractTariff> {

    private String name;
    private double monthlyFee;
    private int clientCount;

    public AbstractTariff(String name, double monthlyFee, int clientCount) {
        this.name = name;
        this.monthlyFee = monthlyFee;
        this.clientCount = clientCount;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getMonthlyFee() { return monthlyFee; }
    public void setMonthlyFee(double monthlyFee) { this.monthlyFee = monthlyFee; }
    public int getClientCount() { return clientCount; }
    public void setClientCount(int clientCount) { this.clientCount = clientCount; }


    @Override
    public int compareTo(AbstractTariff other) {
        return Double.compare(this.monthlyFee, other.monthlyFee);
    }
    public abstract void displayInfo();
}