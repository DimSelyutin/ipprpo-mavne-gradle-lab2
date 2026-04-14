package by.gstu.project.cli;

import by.gstu.project.core.CalculatorService;
import org.fusesource.jansi.AnsiConsole;

public class App {
    public static void main(String[] args) {
        AnsiConsole.systemInstall();
        CalculatorService service = new CalculatorService();
        System.out.println("Maven module-cli result: " + service.sum(7, 5));
        AnsiConsole.systemUninstall();
    }
}
