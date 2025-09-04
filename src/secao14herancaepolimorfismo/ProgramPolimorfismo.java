package secao14herancaepolimorfismo;

import secao14herancaepolimorfismo.entities.heranca.Account;
import secao14herancaepolimorfismo.entities.heranca.SavingsAccount;

public class ProgramPolimorfismo {

    public static void main(String[] args) {

        Account x = new Account(1020, "Alex", 1000.0);
        Account y = new SavingsAccount(1023, "Maria", 1000.0, 0.01);

        x.withdraw(50.0);
        y.withdraw(50.0);

        System.out.println(x.getBalance()); // 945,00
        System.out.println(y.getBalance()); // 950,00

    }
}
