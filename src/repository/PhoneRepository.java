package repository;

import entity.Entry;

import java.sql.SQLException;
import java.util.Collection;

public interface PhoneRepository {
    void addEntry(Entry entry) throws SQLException;
    void deleteEntry(String phoneNumber) throws SQLException;
    Entry get(String phoneNumber) throws SQLException;
    Collection<Entry> getAllEntries() throws SQLException;
}
