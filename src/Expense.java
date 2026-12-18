public class Expense {
    private String name;
    private double amount;
    private String category;



    public Expense(String name, double amount, String category){
        this.name = name;
        this.amount = amount;
        this.category = category;

    }
    public String getName(){
        return this.name;
    }
    public double getAmount(){
        return this.amount;
    }
    public String getCategory(){
        return this.category;
    }
}
