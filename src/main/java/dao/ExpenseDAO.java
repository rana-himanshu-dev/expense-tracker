package dao;

import model.Expense;

import java.util.List;
import java.sql.SQLException;

public interface ExpenseDAO {
    void save(Expense expense) throws SQLException;

    List<Expense> findAll() throws SQLException;

    Expense findById(int id) throws SQLException;

    void deleteById(int id) throws SQLException;

    List<Expense> findByCategory(String category) throws SQLException;



}
