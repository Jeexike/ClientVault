package ui.commands;

import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import storage.PostgresClientStorage;

import java.sql.SQLException;

@Slf4j
public class PrintAllCommand implements Command {

    @Override
    public void execute(String params) {
        try {
            PostgresClientStorage.printAll();
        } catch (SQLException | DatabaseConfigException e) {
            log.error("PRINT ALL command error", e);
        }
    }

    @Override
    public String getDescription() {
        return "P - Вывести всех клиентов";
    }
}
