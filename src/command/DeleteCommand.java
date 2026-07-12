package command;

import entity.Entry;
import input.InputProvider;
import service.PhoneServiceImpl;

import java.io.IOException;

public class DeleteCommand implements Command {
    private PhoneServiceImpl phoneService;
    private InputProvider input;
    public DeleteCommand(InputProvider input, PhoneServiceImpl phoneService) {
        this.input = input;
        this.phoneService = phoneService;
    }
    @Override
    public void execute() {
        System.out.println("Enter phone number to delete:");
        try {
            String phoneNumber = input.readLine();
            Entry result = phoneService.get(phoneNumber);
            if (result != null) {
                phoneService.deleteEntry(phoneNumber);
            } else {
                System.out.println("Entry does not exist.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
