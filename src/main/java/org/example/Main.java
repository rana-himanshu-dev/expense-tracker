package org.example;

import model.Expense;
import service.ExpenseService;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ExpenseService exp = new ExpenseService();
        Scanner sc = new Scanner(System.in);
        boolean choice = true;
        while(choice) {
            System.out.println("Enter the Operation " +
                    " 0. Exit Expense Tracker " +
                    " 1. Adding an Expense" +
                    " 2. Deleting an Existing Expense " +
                    " 3. Show Expense " +
                    " 4. Search Expense by Id " +
                    " 5. Search Expense by Category " +
                    " 6. Show Total Expense ");
            int option = sc.nextInt();
            sc.nextLine();
            switch(option) {
                case 0 :
                    System.out.println("Thankyou for using Expense Tracker ");
                    choice = false;

                    break;
                case 1:
                    System.out.println("Enter Expense Amount:");
                    final double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Expense Category:");
                    String category = sc.nextLine();
                    System.out.println("Enter Expense Description:");
                    String note  = sc.nextLine();
                    Expense e = new Expense(amount,category,note);
                    try {
                        exp.addExpense(e);
                        System.out.println("Expense Added Successfully ");
                    }catch(SQLException | IllegalArgumentException sqle){
                        System.out.println(sqle.getMessage());
                    }
                    break;
                case 2:
                     System.out.println("Enter Expense Id:");
                     int id = sc.nextInt();
                     sc.nextLine();
                     try{
                          exp.delete(id);
                          System.out.println("Expense Deleted Successfully ");
                     }catch(SQLException | IllegalArgumentException sqle){
                         System.out.println(sqle.getMessage());
                     }
                     break;
                case 3:
                    try{
                        System.out.println(exp.getAllExpenses());
                    }catch(SQLException | IllegalArgumentException sqle){
                    System.out.println(sqle.getMessage());
                }
                    break;
                case 4:
                    try{
                        System.out.println("Enter Expense id :- " );
                        int iD = sc.nextInt();
                        sc.nextLine();
                        System.out.println(exp.getExpenseById(iD));
                    }catch(SQLException | IllegalArgumentException sqle){
                        System.out.println(sqle.getMessage());
                    }
                    break;
                case 5:
                    try{
                        System.out.println("Enter Expense Category: ");
                        String cat = sc.nextLine();
                        System.out.println(exp.getExpensesByCategory(cat));
                    }catch(SQLException | IllegalArgumentException sqle){
                        System.out.println(sqle.getMessage());
                    }
                    break;
                case 6:
                    try{
                        System.out.println("Total Expense Amount: " + exp.getTotalExpenses());
                    }catch(SQLException | IllegalArgumentException sqle){
                        System.out.println(sqle.getMessage());
                    }
                    break;
                default:
                    System.out.println("Please enter a valid option");
            }
        }
        sc.close();
    }
}