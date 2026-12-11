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
    }
}