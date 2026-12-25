public class Transaction {
    private double amount;
    private String type;
    private String category;
    private String description;
    public Transaction(){
        this.amount=0;
        this.type="";
        this.category="";
        this.description="";
    }
    public Transaction(double amount,String type,String category,String description ){
        this.amount=setAmount(amount);
        this.type=type;
        this.category=category;
        this.description=description;
    }
    public double getAmount(){
        return amount;
    }
    public double setAmount(double amount){
        if(amount > 0){
            return this.amount = amount;
        }else{
            System.out.println("Invalid Amount");
        }
        return 0.0;
    }
    public String getType(){
        return type;
    }
    public void setType(String type){
        this.type = type;
    }
    public String getCategory(){
        return category;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }
}
