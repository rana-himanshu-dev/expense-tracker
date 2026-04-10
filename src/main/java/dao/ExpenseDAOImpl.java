package dao;

import database.DataBaseConnection;
import model.Expense;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ExpenseDAOImpl implements ExpenseDAO {
    @Override
    public void save(Expense expense) throws SQLException {
        String query = "INSERT INTO expenses(amount,category,note) VALUES(?,?,?)";
        try (Connection con = DataBaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);) {
            ps.setDouble(1, expense.getAmount());
            ps.setString(2, expense.getCategory());
            ps.setString(3, expense.getNote());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Expense> findAll() throws SQLException {
        String query = "SELECT * FROM expenses";
        List<Expense> list = new ArrayList<>();
        try (Connection con = DataBaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                Expense exp = new Expense(rs.getInt("id"),
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getString("note"));
                list.add(exp);
            }

        }
        return list;
    }

    @Override
    public Expense findById(int id) throws SQLException {
        String query = "SELECT * FROM expenses WHERE id = ?";
        Expense ex = null;
        try (Connection con = DataBaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ex = new Expense(rs.getInt("id"), rs.getDouble("amount"), rs.getString("category"), rs.getString("note"));
            }

        }
        return ex;
    }
    @Override
    public void deleteById(int id) throws SQLException{
        String query = "DELETE FROM expenses WHERE id = ?";
        try (Connection con = DataBaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);) {
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
    @Override
    public List<Expense> findByCategory(String category) throws SQLException {
        String query = "SELECT * FROM expenses WHERE category = ?";
        List<Expense> list = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);){
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Expense ex = new Expense(
                        rs.getInt("id"),
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getString("note")
                );
                list.add(ex);
            }
        }
        return list;
    }
}
