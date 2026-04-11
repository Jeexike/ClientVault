package ui.commands;

import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import model.Client;

import storage.PostgresClientStorage;

import java.sql.SQLException;

@Slf4j
public class UpdateCommand implements Command {

    @Override
    public void execute(String params) {
        if (params == null || params.trim().isEmpty()) {
            System.out.println("Использование: UPDATE (id,name,sex,age,AOV)");
            System.out.println("Пример: UPDATE (1,Иван Иванов,м,29,1600)\n");
            return;
        }

        Client client = parseClientParams(params);
        if (client == null) {
            return;
        }

        try {
            if (PostgresClientStorage.update(client)) {
                System.out.println("Клиент успешно обновлен\n");
                log.info("Client updated: {}", client);
            } else {
                System.out.println("Клиент с ID " + client.getId() + " не найден\n");
            }
        } catch (SQLException | DatabaseConfigException e) {
            log.error("UPDATE command error", e);
        }
    }

    private Client parseClientParams(String params) {
        if (!params.startsWith("(") || !params.endsWith(")")) {
            System.out.println("Ошибка: параметры должны быть в скобках");
            System.out.println("Пример: (1,Иван Иванов,м,29,1600)\n");
            return null;
        }

        String content = params.substring(1, params.length() - 1);
        String[] parts = content.split(",");

        if (parts.length != 5) {
            System.out.println("Ошибка: нужно указать 5 параметров: id,name,sex,age,AOV\n");
            return null;
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            String name = parts[1].trim();
            String sex = parts[2].trim();
            int age = Integer.parseInt(parts[3].trim());
            int aov = Integer.parseInt(parts[4].trim());

            if (Client.isValidName(name)) {
                System.out.println(
                        "Ошибка: имя должно содержать только буквы (русские или английские)\n");
                return null;
            }

            if (Client.isValidSex(sex)) {
                System.out.println("Ошибка: пол должен быть 'м' или 'ж'\n");
                return null;
            }

            if (Client.isValidAge(age)) {
                System.out.println("Ошибка: возраст должен быть от 0 до 150 лет\n");
                return null;
            }

            if (Client.isValidAov(aov)) {
                System.out.println("Ошибка: средний чек должен быть неотрицательным\n");
                return null;
            }

            return new Client(id, name, sex, age, aov);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID, возраст и AOV должны быть числами\n");
            return null;
        }
    }

    @Override
    public String getDescription() {
        return "UPDATE (id,name,sex,age,AOV) - Обновить данные клиента";
    }
}
