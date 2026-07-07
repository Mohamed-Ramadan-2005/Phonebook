public class ListCommand implements Command{
    private PhoneService phoneService;
    public ListCommand(PhoneService phoneService) {
        this.phoneService = phoneService;
    }
    @Override
    public void execute() {
        for(Entry entry:phoneService.getAllEntries()){
            System.out.println(entry);
        }
    }
}
