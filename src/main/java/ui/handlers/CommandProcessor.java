package ui.handlers;

import lombok.extern.slf4j.Slf4j;

import ui.commands.Command;
import ui.commands.CreateCommand;
import ui.commands.DeleteCommand;
import ui.commands.GetCommand;
import ui.commands.PrintAllCommand;
import ui.commands.PutCommand;
import ui.commands.UpdateCommand;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class CommandProcessor {
    private final Map<String, Command> commands = new HashMap<>();

    public CommandProcessor() {
        commands.put("GET", new GetCommand());
        commands.put("PUT", new PutCommand());
        commands.put("UPDATE", new UpdateCommand());
        commands.put("DELETE", new DeleteCommand());
        commands.put("CREATE", new CreateCommand());
        commands.put("P", new PrintAllCommand());
    }

    public int processCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String[] parts = input.split("\\s+", 2);
        String commandKey = parts[0].toUpperCase();
        String params = parts.length > 1 ? parts[1] : "";

        Command command = commands.get(commandKey);

        if (command != null) {
            try {
                command.execute(params);
                return 0;
            } catch (Exception e) {
                log.error("Command error", e);
                return 0;
            }
        } else {
            System.out.println("Неизвестная команда\n");
            return 0;
        }
    }

    public void printHelp() {
        System.out.println("\nДоступные команды");
        for (Command command : commands.values()) {
            System.out.println(command.getDescription());
        }
        System.out.println("E - Выход");
    }
}
