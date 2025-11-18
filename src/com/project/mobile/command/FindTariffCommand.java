package com.project.mobile.command;

import com.project.mobile.model.AbstractTariff;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.InputUtil;
import java.util.List;



public class FindTariffCommand implements Command {

    private final MobileCompany company;

    public FindTariffCommand(MobileCompany company) {
        this.company = company;
    }

    @Override
    public void execute() {
        System.out.println("--- Пошук тарифу за діапазоном абонплати ---");
        double minFee = InputUtil.readDouble("Введіть МІНІМАЛЬНУ абонплату:");
        double maxFee = InputUtil.readDouble("Введіть МАКСИМАЛЬНУ абонплату:");

        List<AbstractTariff> found = company.findTariffsByFeeRange(minFee, maxFee);

        if (found.isEmpty()) {
            System.out.println("Тарифів у діапазоні від " + minFee + " до " + maxFee + " не знайдено.");
        } else {
            System.out.println("--- Знайдено " + found.size() + " тариф(ів) ---");
            for (AbstractTariff tariff : found) {
                tariff.displayInfo();
                System.out.println("---------------------------------");
            }
        }
    }

    @Override
    public String getDescription() {
        return "Знайти тариф у заданому діапазоні параметрів";
    }
}