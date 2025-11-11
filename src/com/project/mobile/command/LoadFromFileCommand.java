package com.project.mobile.command;

import com.project.mobile.model.AbstractTariff;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.TariffFileManager;
import java.util.List;

public class LoadFromFileCommand implements Command {

    private final MobileCompany company;
    private final TariffFileManager fileManager;

    public LoadFromFileCommand(MobileCompany company, TariffFileManager fileManager) {
        this.company = company;
        this.fileManager = fileManager;
    }

    @Override
    public void execute() {
        List<AbstractTariff> loadedTariffs = fileManager.loadTariffs();
        company.setTariffs(loadedTariffs);
    }

    @Override
    public String getDescription() {
        return "Завантажити список тарифів з файлу";
    }
}