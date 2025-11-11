package com.project.mobile.util;

import com.project.mobile.model.AbstractTariff;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TariffFileManager {

    private final String filename = "tariffs.dat";

    public void saveTariffs(List<AbstractTariff> tariffs) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tariffs);
            System.out.println("Успішно збережено в " + filename);
        } catch (IOException e) {
            System.out.println("Помилка збереження: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<AbstractTariff> loadTariffs() {
        List<AbstractTariff> tariffs = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Інформація: Файл " + filename + " ще не створено.");
            return tariffs;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tariffs = (List<AbstractTariff>) ois.readObject();
            System.out.println("Успішно завантажено з " + filename);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Помилка завантаження: " + e.getMessage());
        }
        return tariffs;
    }
}