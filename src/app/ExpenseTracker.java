package app;
import model.Expense;
import service.ExpenseService;
import java.io.*;
import java.util.*;
public class ExpenseTracker{
public static void main(String[] args) {
    ExpenseService service = new ExpenseService();
    service.loadFromStorage();
    boolean running = true;
    Scanner input = new Scanner(System.in);
    while(running){
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Show Total");
        System.out.println("4. View By Category");
        System.out.println("5. Exit");
        System.out.println("Enter Choice :- ");
        int choice = input.nextInt();
        input.nextLine();
         switch(choice){
             case 1:
                 boolean addMore = true;
                 while(addMore) {
                     System.out.println("Enter Expense Amount");
                     double amount = input.nextDouble();
                     input.nextLine();
                     System.out.println("Enter Expense Category");
                     String category = input.nextLine();
                     System.out.println("Enter Expense Note");
                     String note = input.nextLine();
                     Expense expense = new Expense(amount, category, note);
                     service.addExpense(expense);
                     System.out.println("Expense Added Successfully! ");
                     System.out.println("Add more Expenses y ---> (yes) n------>(No)");
                     String c = input.nextLine();
                     if(!c.equalsIgnoreCase("y")){
                         addMore = false;
                     }
                 }
                 break;
             case 2:
                   ArrayList<Expense>ex = service.getAllExpenses();
                   for(Expense e:ex){
                       System.out.println(e);
                   }
                 break;
             case 3:
                  System.out.println("Total Expense Amount: " + service.getTotalExpenses() );
                 break;
             case 4:
                 System.out.println("Enter Expense Category");
                 String cat = input.nextLine();
                 ArrayList<Expense> filtered = service.getExpenseByCategory(cat);
                 for(Expense e:filtered){
                     System.out.println(e);
                 }
                 break;
             case 5:
                 service.savetoStorage();
                 running = false;
                 System.out.println("Thanks for using Expense Tracker");
                 break;

             default:
                 System.out.println("Invalid Choice Try Again");
                 break;
         }


    }
}
}
