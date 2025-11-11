package com.project.mobile.command;

import com.project.mobile.model.AbstractTariff;
import com.project.mobile.model.BasicTariff;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.InputUtil;

public class AddTariffCommand implements Command {

    private final MobileCompany company;

    public AddTariffCommand(MobileCompany company) {
        this.company = company;
    }

    @Override
    public void execute() {
        System.out.println("--- Додавання нового тарифу ---");
        String name = InputUtil.readString("Введіть назву:");
        double fee = InputUtil.readDouble("Введіть абонплату (грн):");
        int clients = InputUtil.readInt("Введіть к-сть клієнтів:");
        int minutes = InputUtil.readInt("Введіть к-сть хвилин:");
        int data = InputUtil.readInt("Введіть к-сть Інтернету (ГБ):");
        int sms = InputUtil.readInt("Введіть к-сть СМС:");

        AbstractTariff tariff = new BasicTariff(name, fee, clients, minutes, data, sms);
        this.company.addTariff(tariff);

        System.out.println("Тариф '" + name + "' успішно додано!");
    }

    @Override
    public String getDescription() {
        return "Додати новий тариф до компанії";
    }
}