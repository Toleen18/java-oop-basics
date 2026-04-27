public class BankAcoount {
    public String Owner ;
    public double balance ;

    public void deposit (double amount){
        double sum = balance + amount ;
        System.out.println("Your balance after deposit : "+ sum);
    }

    public void Withdraw (double amount ){
        if(balance > amount){
            double sub = balance - amount;
            System.out.println("Your balance account after Withdraw is : " + sub);
        } else {
            System.out.println("Error .. ");
        }
    }


}
