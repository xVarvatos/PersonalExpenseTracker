import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseTracker tracker = new ExpenseTracker();
        int choice = 0;
        while(choice != 5){
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            switch(choice){
                case 1:{
                    String type = "Income";
                    System.out.print("Enter the Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter the Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter the description: ");
                    String description = sc.nextLine();
                    Transaction t1 = new Transaction(
                        amount,
                        type,
                        category,
                        description
                    );
                    tracker.addTransaction(t1);
                    System.out.println("Income added");
                    break;
                }
                case 2:{
                    String type = "Expense";
                    System.out.print("Enter the Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter the Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter the description: ");
                    String description = sc.nextLine();
                    Transaction t1 = new Transaction(
                        amount,
                        type,
                        category,
                        description
                    );
                    tracker.addTransaction(t1);
                    System.out.println("Expense Added");    
                    break;
                }
                case 3:{
                    System.out.println("All tractions");
                    tracker.viewTransactions();
                    break;
                }
                case 4:
                    System.out.println("Your Current Balance : Rs. " + tracker.calculateBalance());
                    break;
                default:
                    System.out.println("Invalid choice");
            }
              
        }
        if(choice==5){
            System.out.println("Exiting the Program");
        }
        sc.close();

    }
}