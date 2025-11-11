package com.project.mobile.command;

import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.TariffFileManager;

public class SaveToFileCommand implements Command {

    private final MobileCompany company;
    private final TariffFileManager fileManager;

    public SaveToFileCommand(MobileCompany company, TariffFileManager fileManager) {
        this.company = company;
        this.fileManager = fileManager;
    }

    @Override
    public void execute() {
        fileManager.saveTariffs(company.getTariffs());
    }

    @Override
    public String getDescription() {
        return "Зберегти поточний список тарифів у файл";
    }
}