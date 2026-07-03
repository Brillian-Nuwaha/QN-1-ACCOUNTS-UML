package Main;
import model.CurrentAccount;
import model.Customer;
import model.SavingsAccount;
public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Brillian");
        SavingsAccount savings =
                new SavingsAccount("S001", 500000, 10);
        CurrentAccount current =
                new CurrentAccount("C001", 200000, 100000);
        customer.addAccount(savings);
        customer.addAccount(current);
        savings.deposit(100000);
        savings.withdraw(150000);
        savings.addInterest();
        current.withdraw(250000);
        System.out.println("===== SAVINGS ACCOUNT =====");
        System.out.println(savings.generateStatement());
        System.out.println();
        System.out.println("===== CURRENT ACCOUNT =====");
        System.out.println(current.generateStatement());
        System.out.println();
        System.out.println("Customer Total Worth = "
                + customer.totalWorth());
    }
}
