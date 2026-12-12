import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while(choice != 5){
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Tractions");
            System.out.println("4. View Balance");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Income added");
                    break;
                case 2:
                    System.out.println("Expense Added");    
                    break;
                case 3:
                    System.out.println("All tractions");
                    break;
                case 4:
                    System.out.println("Viewing balance");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
              
        }
        if(choice==5){
            System.out.println("Exiting the Program");
        }
        Transaction t1 = new Transaction(
            15000,"Income","Salary","Monthly Salary"
        );
        Transaction t2 = new Transaction(
            500,"Expense","Food","Dinner"
        );
        //amount
        System.out.println(t1.getAmount());
        t1.setAmount(20000);
        System.out.println(t1.getAmount());
        System.out.println(t2.getAmount());
        // //type
        // System.out.println(t1.type);
        // System.out.println(t2.type);
        // //catergory
        // System.out.println(t1.category);
        // System.out.println(t2.category);
        // //description
        // System.out.println(t1.description);
        // System.out.println(t2.description);


    }
}