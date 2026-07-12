package command;

import entity.Entry;
import input.InputProvider;
import service.PhoneServiceImpl;

import java.io.IOException;

public class AddCommand implements Command {
    private PhoneServiceImpl phoneService;
    private InputProvider input;

    public AddCommand(InputProvider input, PhoneServiceImpl phoneService) {
        this.input = input;
        this.phoneService = phoneService;
    }

    @Override
    public void execute() {
        System.out.println("Please insert record (format: name;phone;city):");
        try {
            String line = input.readLine();
            String[] data = line.split(";");
            if (data.length == 3) {
                phoneService.addEntry(new Entry(data[0], data[1], data[2]));
            } else {
                System.out.println("Invalid format.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
