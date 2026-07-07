import java.io.IOException;

public class DeleteCommand implements Command{
    private PhoneService phoneService;
    private InputProvider input;
    public DeleteCommand(InputProvider input, PhoneService phoneService) {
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
                System.out.println("Deleted successfully.");
            } else {
                System.out.println("Entry does not exist.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
