package com.project.mobile.command;

import com.project.mobile.service.MobileCompany;

public class SortTariffsCommand implements Command {

    private final MobileCompany company;

    public SortTariffsCommand(MobileCompany company) {
        this.company = company;
    }

    @Override
    public void execute() {
        if (company.getTariffs().isEmpty()) {
            System.out.println("Нема чого сортувати. Список порожній.");
            return;
        }

        company.sortTariffsByFee();
        System.out.println("Тарифи відсортовано за зростанням абонплати.");
        new ShowTariffListCommand(company).execute();
    }

    @Override
    public String getDescription() {
        return "Відсортувати тарифи за абонентською платою";
    }
}