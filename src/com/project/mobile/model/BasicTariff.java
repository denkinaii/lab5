package com.project.mobile.model;

public class BasicTariff extends AbstractTariff {

    private int minutes;
    private int dataGb;
    private int smsCount;

    public BasicTariff(String name, double monthlyFee, int clientCount,
                       int minutes, int dataGb, int smsCount) {
        super(name, monthlyFee, clientCount);
        this.minutes = minutes;
        this.dataGb = dataGb;
        this.smsCount = smsCount;
    }
    public int getMinutes() { return minutes; }
    public void setMinutes(int minutes) { this.minutes = minutes; }
    public int getDataGb() { return dataGb; }
    public void setDataGb(int dataGb) { this.dataGb = dataGb; }
    public int getSmsCount() { return smsCount; }
    public void setSmsCount(int smsCount) { this.smsCount = smsCount; }

    @Override
    public void displayInfo() {
        System.out.println("--- Тариф: " + getName() + " ---");
        System.out.println("  Тип: Базовий");
        System.out.println("  Абонплата: " + getMonthlyFee() + " грн/міс");
        System.out.println("  Клієнтів: " + getClientCount());
        System.out.println("  Хвилини: " + this.minutes);
        System.out.println("  Інтернет: " + this.dataGb + " ГБ");
        System.out.println("  СМС: " + this.smsCount);
    }
}