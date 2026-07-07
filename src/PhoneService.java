import java.util.Collection;
import java.util.HashMap;

public class PhoneService {
    private HashMap<String,Entry> allEntries;
    public PhoneService(){
        this.allEntries = new HashMap<>();
    }
    public void addEntry(Entry entry) {
        allEntries.put(entry.phoneNumber(), entry);
    }
    public void deleteEntry(String phoneNumber){
        allEntries.remove(phoneNumber);
    }
    public Entry get(String phoneNumber){
        return allEntries.get(phoneNumber);
    }
    public Collection<Entry> getAllEntries() {
        return allEntries.values();
    }
}
