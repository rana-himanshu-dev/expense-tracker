package model;
public class Expense {
    private int id;
    private double amount;
    private String category;
    private String note;
    public Expense(double amount, String category, String note) {
        this.amount = amount;
        this.category = category;
        this.note = note;
    }
    public Expense(int id, double amount, String category, String note) {
        this.amount = amount;
        this.category = category;
        this.note = note;
        this.id = id;
    }
    public double getAmount(){
        return amount;
    }
    public  String getCategory(){
        return category;
    }
    public String getNote(){
        return note;
    }
    public int getId(int id){
        return  id;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setNote(String note){
        this.note = note;
    }
    @Override
    public String toString(){
        return  id + ". | "+  " ₹" +  amount + " | " + category + " | " + note;
    }
}
