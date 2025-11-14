package com.project.mobile.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.project.mobile.model.AbstractTariff;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TariffFileManager {

    private static final Logger logger = LogManager.getLogger(TariffFileManager.class);
    private final String filename = "tariffs.dat";

    public void saveTariffs(List<AbstractTariff> tariffs) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tariffs);
            logger.info("Список тарифів ({}) шт. успішно збережено у файл {}", tariffs.size(), filename);
            System.out.println("Успішно збережено в " + filename);
        } catch (IOException e) {
            logger.error("ПОМИЛКА ЗБЕРЕЖЕННЯ ФАЙЛУ! Не можу записати в {}.", filename, e);
            System.out.println("Помилка збереження: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<AbstractTariff> loadTariffs() {
        List<AbstractTariff> tariffs = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) {
            logger.warn("Файл {} ще не існує. Повертаю порожній список.", filename);
            System.out.println("Інформація: Файл " + filename + " ще не створено.");
            return tariffs;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tariffs = (List<AbstractTariff>) ois.readObject();
            logger.info("Список тарифів ({}) шт. успішно завантажено з файлу {}", tariffs.size(), filename);
            System.out.println("Успішно завантажено з " + filename);
        } catch (IOException | ClassNotFoundException e) {
            logger.error("ПОМИЛКА ЗАВАНТАЖЕННЯ ФАЙЛУ! Файл {} пошкоджений.", filename, e);
            System.out.println("Помилка завантаження: " + e.getMessage());
        }
        return tariffs;
    }
}