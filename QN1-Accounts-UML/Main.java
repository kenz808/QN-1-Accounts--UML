public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("John Doe");
        
        SavingsAccount sa = new SavingsAccount("SA001", 1000.0, 5.0);
        CurrentAccount ca = new CurrentAccount("CA001", 500.0, 200.0);
        
        customer.addAccount(sa);
        customer.addAccount(ca);
        
        System.out.println(sa.generateStatement());
        sa.withdraw(500);
        sa.addInterest();
        System.out.println("After withdrawal & interest:");
        System.out.println(sa.generateStatement());
        
        System.out.println("---");
        
        System.out.println(ca.generateStatement());
        ca.withdraw(600);
        System.out.println("After withdrawing 600 (within overdraft):");
        System.out.println(ca.generateStatement());
        
        System.out.println("---");
        System.out.println("Customer Total Worth: " + customer.totalWorth());
    }
}
