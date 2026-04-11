package ui.commands;

import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import storage.PostgresClientStorage;

import java.sql.SQLException;

@Slf4j
public class DeleteCommand implements Command {

    @Override
    public void execute(String params) {
        if (params == null || params.trim().isEmpty()) {
            System.out.println("Использование: DELETE <id>\n");
            return;
        }

        try {
            int id = Integer.parseInt(params.trim());

            if (PostgresClientStorage.delete(id)) {
                System.out.println("Клиент успешно удален\n");
                log.info("Client deleted: id={}", id);
            } else {
                System.out.println("Клиент с ID " + id + " не найден\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом\n");
        } catch (SQLException | DatabaseConfigException e) {
            log.error("DELETE command error", e);
        }
    }

    @Override
    public String getDescription() {
        return "DELETE <id> - Удалить клиента";
    }
}
