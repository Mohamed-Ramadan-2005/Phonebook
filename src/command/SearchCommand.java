package command;

import entity.Entry;
import input.InputProvider;
import service.PhoneServiceImpl;

import java.io.IOException;

public class SearchCommand implements Command {
    private PhoneServiceImpl phoneService;
    private InputProvider input;

    public SearchCommand(InputProvider input, PhoneServiceImpl phoneService) {
        this.input = input;
        this.phoneService = phoneService;
    }

    @Override
    public void execute() {
        System.out.println("Enter phone number to search:");
        try {
            String phoneNumber = input.readLine();
            Entry result = phoneService.get(phoneNumber);
            if (result != null) {
                System.out.println(result);
            } else {
                System.out.println("Entry not found.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
