package secao14herancaepolimorfismo;

import secao14herancaepolimorfismo.entities.heranca.Account;
import secao14herancaepolimorfismo.entities.heranca.BusinessAccount;
import secao14herancaepolimorfismo.entities.heranca.SavingsAccount;

public class ProgramInheritance {

    public static void main(String[] args) {

        Account acc = new Account(1001, "Alex", 0.0);

        BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.00);

        // UPCASTING
        Account acc1 = bacc; // BusinessAccount é uma Account devido a herança.
        Account acc2 = new BusinessAccount(1003, "Bob", 0.0, 200.00); // Pegar um objeto que é de alguma subclasse e atribuir para uma variável da super classe.
        Account acc3 = new SavingsAccount(1004, "Anna", 0.0, 0.01);

        // DOWNCASTING
        // BusinessAccount acc4 = acc2; // > Dessa forma aqui gera erro de imcompatibilidade
        BusinessAccount acc4 = (BusinessAccount) acc2;
        acc4.loan(100.00);

        // BusinessAccount acc5 = (BusinessAccount)acc3; // > SavingsAccount cannot be cast to class BusinessAccount
        // Neste caso o erro não ocorreu em tempo de execução e sim apenas em tempo de execução.

        // Evitando erros de casting com uso de instanceof
        if (acc3 instanceof BusinessAccount) {
            BusinessAccount acc5 = (BusinessAccount)acc3;
            acc5.loan(200.00);
            System.out.println("Loan [OK]");
        }

        if (acc3 instanceof SavingsAccount) {
            SavingsAccount acc5 = (SavingsAccount)acc3;
            acc5.updateBalance();
            System.out.println("Update!");
        }

    }
}
