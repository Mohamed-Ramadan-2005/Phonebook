package repository;

import entity.Entry;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class JdbcPhoneRepository implements PhoneRepository {
    private final Connection connection;

    public JdbcPhoneRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void addEntry(Entry entry) throws SQLException {
        String sql = "insert into phone_entries (name,phone_number,city) values (?,?,?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, entry.name());
        statement.setString(2, entry.phoneNumber());
        statement.setString(3, entry.city());
        statement.executeUpdate();
    }

    @Override
    public void deleteEntry(String phoneNumber) throws SQLException {
        String sql = "delete from phone_entries where phone_number = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, phoneNumber);
        statement.executeUpdate();
    }

    @Override
    public Entry get(String phoneNumber) throws SQLException {
        String sql = "select name,phone_number,city from phone_entries where phone_number = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, phoneNumber);
        try (ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                String name = resultSet.getString("name");
                String phone_number = resultSet.getString("phone_number");
                String city = resultSet.getString("city");
                return new Entry(name, phone_number, city);
            }
        }
        return null;
    }

    @Override
    public Collection<Entry> getAllEntries() throws SQLException {
        String sql = "select name,phone_number,city from phone_entries";
        List<Entry> entries = new ArrayList<>();
        PreparedStatement statement = connection.prepareStatement(sql);
        try (ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String phone_number = resultSet.getString("phone_number");
                String city = resultSet.getString("city");
                entries.add(new Entry(name, phone_number, city));
            }
        }
        return entries;
    }
}
