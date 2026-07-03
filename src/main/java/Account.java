public abstract class Account implements Statement {
    // Attributes
    protected String accountNo;
    protected double balance;
   //Constructor
   public Account (String accountNo, double opening) {
       this.accountNo = accountNo;
       this.balance = opening;
   }
   //Deposit money into the account
   public void deposit (double amount) {
       if (amount > 0) {
           balance += amount ;
       }
   }
     
   //Abstract method to be implemented by subclasses
   public abstract boolean withdraw(double amount);
   
  //Returns the current balance 
   public double getBalance() {
       return balance;
   }
  //Implementation of the Statement interface
  @Override
  public String generateStatement() {
      return "Acount Number: " + accountNo +
             "\nCurrent Balance: " + balance;
  }
  
