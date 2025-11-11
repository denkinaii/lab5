package com.project.mobile.app;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.TariffFileManager;
import com.project.mobile.model.BasicTariff;

public class Main {

    public static void main(String[] args) {
        MobileCompany company = new MobileCompany();
        TariffFileManager fileManager = new TariffFileManager();
        company.addTariff(new BasicTariff("Лайт", 120.0, 1500, 500, 10, 50));
        company.addTariff(new BasicTariff("Ультра", 300.0, 800, 2000, 40, 300));
        company.addTariff(new BasicTariff("Стандарт", 200.0, 4200, 1000, 25, 100));
        Menu menu = new Menu(company, fileManager);
        menu.run();
    }
}