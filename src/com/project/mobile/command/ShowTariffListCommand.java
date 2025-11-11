package com.project.mobile.command;

import com.project.mobile.model.AbstractTariff;
import com.project.mobile.service.MobileCompany;
import java.util.List;

public class ShowTariffListCommand implements Command {
    private final MobileCompany company;
    public ShowTariffListCommand(MobileCompany company) {
        this.company = company;
    }

    @Override
    public void execute() {
        List<AbstractTariff> tariffs = company.getTariffs();

        if (tariffs.isEmpty()) {
            System.out.println("Список тарифів порожній.");
            return;
        }

        System.out.println("--- Повний список тарифів (" + tariffs.size() + " шт.) ---");
        for (AbstractTariff tariff : tariffs) {
            tariff.displayInfo();
            System.out.println("---------------------------------");
        }
    }

    @Override
    public String getDescription() {
        return "Показати список всіх доступних тарифів";
    }
}