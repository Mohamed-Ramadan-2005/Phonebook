package command;

import entity.Entry;
import service.PhoneServiceImpl;

public class ListCommand implements Command {
    private PhoneServiceImpl phoneService;
    public ListCommand(PhoneServiceImpl phoneService) {
        this.phoneService = phoneService;
    }
    @Override
    public void execute() {
        for(Entry entry:phoneService.getAllEntries()){
            System.out.println(entry);
        }
    }
}
