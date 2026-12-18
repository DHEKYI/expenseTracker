import java.util.Scanner;
import java.util.ArrayList;


public class ExpenseTracker {


    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();


       String reply ="y";
       while(reply.equals("y")) {

           System.out.println("enter your expense name");
           String name = scan.nextLine();
           System.out.println("enter amount");

           while(!scan.hasNextDouble()){
               System.out.println("numbers only, try again");
               scan.next();
           }
           double amount =scan.nextDouble();;


           scan.nextLine();
           System.out.println("which category? ");
           String category = scan.nextLine();

           Expense e = new Expense(name, amount, category);
           expenses.add(e);

           System.out.println("do you want to add more? y/n");
           reply = scan.nextLine();

       }
        showExpenses(expenses);
       System.out.println("which number to delete?: ");

        int number = scan.nextInt();
        if(number >=1 && number <= expenses.size()){
            expenses.remove(number -1);
        } else {
            System.out.println("that number doesn't exist");
        }

        showExpenses(expenses);



    }
    public static void showExpenses(ArrayList<Expense> expenses){
        double total = 0;
        for(int i =0; i <expenses.size(); i ++){

            total = total + expenses.get(i).getAmount();
            System.out.println((i + 1) + ". "+expenses.get(i).getName());


            System.out.println(expenses.get(i).getAmount());
            System.out.println(expenses.get(i).getCategory());
        }
        System.out.println("total amount:" + total);



    }
}
