package storage;
import java.util.*;
import java.io.*;
import model.Expense;

public class ExpenseFileStorage {
    public void saveExpense(ArrayList<Expense>expenses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("expenses.txt"))) {
            for (Expense e : expenses) {
                writer.println(e.getAmount() + "," + e.getCategory() + "." + e.getNote());
            }
            System.out.println("Expense saved Successfully!");
        } catch (IOException ex) {
            System.out.println("Error Saving File " + ex.getMessage());
        }
    }
    public ArrayList<Expense> loadExpense(){
        ArrayList<Expense>loadexpenses = new ArrayList<>();
        String filename = "expenses.txt";
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String line;
            while(((line  = reader.readLine())!=null)){
                String[] parts = line.split(",");
                if(parts.length==3){
                    double amount = Double.parseDouble(parts[0]);
                    String category = parts[1];
                    String note = parts[2];
                    Expense exp = new Expense(amount,category,note);
                    loadexpenses.add(exp);
                }
            }
        }catch(IOException ex){
            System.out.println("Error Loading File " + ex.getMessage());
        }

     return loadexpenses;
    }
}
