package ui.commands;

public interface Command {
    void execute(String params);

    String getDescription();
}
