package ui;

import java.util.Scanner;

public interface View {
    Scanner scanner = new Scanner(System.in);

    void show();

    int handleInput();
}
