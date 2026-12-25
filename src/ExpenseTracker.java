import java.util.ArrayList;
public class ExpenseTracker {
    ArrayList<Transaction> transactions = new ArrayList<>();
    public void addTransaction(Transaction transaction){
        transactions.add(transaction);
    }

    public void viewTransactions(){
        for(int i =0; i<transactions.size();i++){
            System.out.print(transactions.get(i).getAmount()+" | ");
            System.out.print(transactions.get(i).getType()+" | ");
            System.out.print(transactions.get(i).getCategory()+" | ");
            System.out.print(transactions.get(i).getDescription());
            System.out.println();
        }
    }
    public double calculateTotalIncome(){
        double total = 0.0;
        for(int i =0; i<transactions.size();i++){
            if(transactions.get(i).getType().equals("Income")){
                total += transactions.get(i).getAmount();
            }
        }
        return total;
    }
    public double calculateTotalExpense(){
        double total = 0.0;
        for(int i =0; i<transactions.size();i++){
            if(transactions.get(i).getType().equals("Expense")){
                total += transactions.get(i).getAmount();
            }
        }
        return total;
    }

    public double calculateBalance(){
        return calculateTotalIncome()-calculateTotalExpense();
    }
}
