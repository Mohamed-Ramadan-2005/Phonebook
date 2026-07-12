package service;

import entity.Entry;
import repository.PhoneRepository;

import java.sql.SQLException;
import java.util.Collection;

public class PhoneServiceImpl implements PhoneService {
    private final PhoneRepository phoneRepository;
    public PhoneServiceImpl(PhoneRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }
    @Override
    public void addEntry(Entry entry) {
        try {
            phoneRepository.addEntry(entry);
            System.out.println("Successfully added entry.");
        } catch (SQLException e) {
            System.out.println("Error adding entry, "+e.getMessage());
        }
    }
    @Override
    public void deleteEntry(String phoneNumber) {
        try {
            phoneRepository.deleteEntry(phoneNumber);
            System.out.println("Successfully deleted entry.");
        } catch (SQLException e) {
            System.out.println("Error deleting entry, "+e.getMessage());
        }
    }
    @Override
    public Entry get(String phoneNumber){
        try {
            return phoneRepository.get(phoneNumber);
        } catch (SQLException e) {
            System.out.println("Error getting entry, "+e.getMessage());
        }
        return null;
    }
    @Override
    public Collection<Entry> getAllEntries() {
        try {
            return phoneRepository.getAllEntries();
        } catch (SQLException e) {
            System.out.println("Error getting all entries, "+e.getMessage());
        }
        return null;
    }
}
