package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.ExpenseDAO;
import dao.ExpenseDAOImpl;
import model.Expense;

public class ExpenseService {
    private final ExpenseDAO dao = new ExpenseDAOImpl();

    public void addExpense(Expense expense) throws SQLException {
        if (expense.getNote() == null) throw new  IllegalArgumentException("Note can't be null!");
        if (expense.getCategory() == null) throw new IllegalArgumentException("Category can't be null!");
        if (expense.getAmount() <= 0) throw new IllegalArgumentException("Amount can't be negative!");
        dao.save(expense);
    }

    public List<Expense> getAllExpenses() throws SQLException {
        return dao.findAll();
    }

    public double getTotalExpenses() throws SQLException {
        List<Expense> expenses = dao.findAll();
        double sum = 0;
        for (Expense expense : expenses) {
            sum += expense.getAmount();
        }
        return sum;
    }

    public List<Expense> getExpensesByCategory(String category) throws SQLException {
        if (category == null || category.isEmpty()) throw new IllegalArgumentException("Category can't be null!");
        return dao.findByCategory(category);
    }

    public Expense getExpenseById(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("ID must be Greagter than Zero !");
        return dao.findById(id);
    }

    public void delete(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("ID must be Greagter than Zero !");
        dao.deleteById(id);

    }

}