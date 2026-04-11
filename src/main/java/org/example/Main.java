package org.example;

import databases.configurations.DatabaseConfig;
import databases.exceptions.DatabaseConfigException;

import lombok.extern.slf4j.Slf4j;

import ui.AppView;

@Slf4j
public class Main {
    public static void main(String[] args) {
        log.info("Application started");

        try {
            DatabaseConfig.getDataSource();
            log.info("Database connection established");

            AppView appView = new AppView();
            appView.start();

        } catch (DatabaseConfigException e) {
            log.error("Database error: {}", e.getMessage());
            System.exit(1);
        } finally {
            DatabaseConfig.closeDataSource();
        }

        log.info("Application finished");
    }
}
