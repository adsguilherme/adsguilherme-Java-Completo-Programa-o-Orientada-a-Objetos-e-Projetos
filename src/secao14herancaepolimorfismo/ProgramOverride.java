package secao14herancaepolimorfismo;

import secao14herancaepolimorfismo.entities.heranca.Account;
import secao14herancaepolimorfismo.entities.heranca.BusinessAccount;
import secao14herancaepolimorfismo.entities.heranca.SavingsAccount;

public class ProgramOverride {

    public static void main(String[] args) {

        Account acc1 = new Account(1001, "Alex", 1000.0);
        acc1.withdraw(200.0); // Chamou o método que foi instanciado em Account com o cálculo da taxa.
        System.out.println(acc1.getBalance()); // 1000 - 200 - 5 = 795,00 de saldo

        Account acc2 = new SavingsAccount(1002, "Maria", 1000.0, 0.01); // Upcasting
        acc2.withdraw(200); // Sopreposição/sobrescrita pois chamou o método que foi instanciado em SavingsAccount sem o cálculo da taxa.
        System.out.println(acc2.getBalance()); // 1000 - 200 = 800,00 de saldo

        Account acc3 = new BusinessAccount(1003, "Bob", 1000.0, 500.0);
        acc3.withdraw(200);
        System.out.println(acc3.getBalance()); // 1000 - 205 - 2 = 793,00 de saldo
    }
}
