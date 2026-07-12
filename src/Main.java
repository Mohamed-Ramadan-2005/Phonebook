import DB.DatabaseConnection;
import command.AddCommand;
import command.DeleteCommand;
import command.ListCommand;
import command.SearchCommand;
import input.ConsoleInputProvider;
import input.InputProvider;
import repository.JdbcPhoneRepository;
import repository.PhoneRepository;
import service.PhoneServiceImpl;
import ui.MenuHandler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            InputProvider input = new ConsoleInputProvider(br);
            PhoneRepository phoneRepository = new JdbcPhoneRepository(DatabaseConnection.getConnection());
            PhoneServiceImpl phoneService = new PhoneServiceImpl(phoneRepository);
            MenuHandler menu = new MenuHandler();
            menu.addCommand('N', new AddCommand(input, phoneService));
            menu.addCommand('D', new DeleteCommand(input, phoneService));
            menu.addCommand('S', new SearchCommand(input, phoneService));
            menu.addCommand('L', new ListCommand(phoneService));
            menu.addCommand('Q', () -> {
                System.out.println("Exiting Phonebook...");
                System.exit(0);
            });
            System.out.println("Welcome to Phonebook");
            while (true) {
                System.out.println("\nOptions: [N] New Entry | [D] Delete Entry | [S] Search for Entry | [L] List Entry | [Q] Quit");
                System.out.println("Choose an option:");
                try {
                    String in = input.readLine();
                    if (in != null && !in.isEmpty()) {
                        char op = in.charAt(0);
                        menu.executeCommand(op);
                    }
                } catch (IOException e) {
                    System.out.println("System Error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}