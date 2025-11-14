package com.project.mobile.command;

// ... (імпорти)
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.project.mobile.model.AbstractTariff;
import com.project.mobile.model.BasicTariff;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.InputUtil;

public class AddTariffCommand implements Command {

    private static final Logger logger = LogManager.getLogger(AddTariffCommand.class);
    private final MobileCompany company;

    public AddTariffCommand(MobileCompany company) {
        this.company = company;
    }

    @Override
    public void execute() {
        logger.debug("Початок виконання AddTariffCommand.");
        System.out.println("--- Додавання нового (базового) тарифу ---");
        // ... (код збору даних)
        String name = InputUtil.readString("Введіть назву:");
        double fee = InputUtil.readDouble("Введіть абонплату (грн):");
        int clients = InputUtil.readInt("Введіть к-сть клієнтів:");
        int minutes = InputUtil.readInt("Введіть к-сть хвилин:");
        int data = InputUtil.readInt("Введіть к-сть Інтернету (ГБ):");
        int sms = InputUtil.readInt("Введіть к-сть СМС:");

        AbstractTariff tariff = new BasicTariff(name, fee, clients, minutes, data, sms);
        this.company.addTariff(tariff);

        // --- ВИПРАВЛЕНО ТУТ ---
        logger.info("Новий тариф '{}' (абонплата: {}) успішно створено.", name, fee);
        System.out.println("✅ Тариф '" + name + "' успішно додано!");
    }

    @Override
    public String getDescription() {
        return "Додати новий тариф до компанії";
    }
}