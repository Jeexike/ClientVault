package ui.commands;

import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import storage.PostgresClientStorage;

import java.sql.SQLException;

@Slf4j
public class CreateCommand implements Command {

    @Override
    public void execute(String params) {
        if (params == null || params.trim().isEmpty()) {
            System.out.println("Использование: CREATE <filename>");
            System.out.println("Пример: CREATE backup.csv\n");
            return;
        }

        try {
            String filename = params.trim();
            if (PostgresClientStorage.create(filename)) {
                System.out.println("Данные экспортированы в файл: " + filename + "\n");
                log.info("Data exported to: {}", filename);
            } else {
                System.out.println("Ошибка при создании файла\n");
            }
        } catch (SQLException | DatabaseConfigException e) {
            log.error("CREATE command error", e);
        }
    }

    @Override
    public String getDescription() {
        return "CREATE <filename> - Экспорт данных в CSV файл";
    }
}
