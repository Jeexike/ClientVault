package ui;

import lombok.extern.slf4j.Slf4j;

import ui.handlers.CommandProcessor;

@Slf4j
public class AppView implements View {
    private final CommandProcessor commandProcessor;

    public AppView() {
        this.commandProcessor = new CommandProcessor();
    }

    @Override
    public void show() {
        System.out.println("Система управления клиентами");
        commandProcessor.printHelp();
        System.out.print("> ");
    }

    @Override
    public int handleInput() {
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("E")) {
            System.out.println("До свидания!");
            log.info("User exited the application");
            return -1;
        }

        return commandProcessor.processCommand(input);
    }

    public void start() {
        while (true) {
            show();
            int result = handleInput();
            if (result == -1) {
                break;
            }
        }
        scanner.close();
    }
}
