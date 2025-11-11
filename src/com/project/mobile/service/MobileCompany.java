package com.project.mobile.service;

import com.project.mobile.model.AbstractTariff;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MobileCompany {

    private List<AbstractTariff> tariffs;

    public MobileCompany() {
        this.tariffs = new ArrayList<>();
    }

    public void addTariff(AbstractTariff tariff) {
        this.tariffs.add(tariff);
    }

    public List<AbstractTariff> getTariffs() {
        return this.tariffs;
    }

    public void setTariffs(List<AbstractTariff> tariffs) {
        this.tariffs = tariffs;
    }

    public int getTotalClients() {
        int total = 0;
        for (AbstractTariff tariff : tariffs) {
            total += tariff.getClientCount();
        }
        return total;
    }

    public void sortTariffsByFee() {
        Collections.sort(this.tariffs);
    }

    public List<AbstractTariff> findTariffsByFeeRange(double minFee, double maxFee) {
        List<AbstractTariff> foundTariffs = new ArrayList<>();

        for (AbstractTariff tariff : tariffs) {
            if (tariff.getMonthlyFee() >= minFee && tariff.getMonthlyFee() <= maxFee) {
                foundTariffs.add(tariff);
            }
        }
        return foundTariffs;
    }
}