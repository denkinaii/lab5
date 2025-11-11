package com.project.mobile.command;

import com.project.mobile.service.MobileCompany;

public class CalculateTotalClientsCommand implements Command {

    private final MobileCompany company;

    public CalculateTotalClientsCommand(MobileCompany company) {
        this.company = company;
    }

    @Override
    public void execute() {
        int total = company.getTotalClients();
        System.out.println("=========================================");
        System.out.println("Загальна кількість клієнтів у компанії: " + total);
        System.out.println("=========================================");
    }

    @Override
    public String getDescription() {
        return "Підрахувати загальну кількість клієнтів";
    }
}