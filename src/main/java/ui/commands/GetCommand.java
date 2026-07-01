package ui.commands;

import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import model.Client;

import storage.PostgresClientStorage;

import java.sql.SQLException;

@Slf4j
public class GetCommand implements Command {

    @Override
    public void execute(String params) {
        if (params == null || params.trim().isEmpty()) {
            System.out.println("Использование: GET <id>");
            return;
        }

        try {
            int id = Integer.parseInt(params.trim());
            Client client = PostgresClientStorage.get(id);

            if (client != null) {
                System.out.println("\n=== Клиент найден ===");
                System.out.printf("ID: %d%n", client.getId());
                System.out.printf("Имя: %s%n", client.getName());
                System.out.printf("Пол: %s%n", client.getSex());
                System.out.printf("Возраст: %d%n", client.getAge());
                System.out.printf("Средний чек: %d%n", client.getAov());
                System.out.println();
            } else {
                System.out.println("Клиент с ID " + id + " не найден\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом\n");
        } catch (SQLException | DatabaseConfigException e) {
            System.out.println("Ошибка базы данных: " + e.getMessage() + "\n");
            log.error("GET command error", e);
        }
    }

    @Override
    public String getDescription() {
        return "GET <id> - Получить клиента по ID";
    }
}
