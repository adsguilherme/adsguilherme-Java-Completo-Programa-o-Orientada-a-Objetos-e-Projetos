package secao14herancaepolimorfismo.entities.heranca;

public class BusinessAccount extends Account {

    private Double loanLimit;

    public BusinessAccount(){
        super();
    }

    public BusinessAccount(Integer number, String holder, Double balance, Double loanLimit) {
        super(number, holder, balance);
        this.loanLimit = loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void loan(double amount){
        if (amount <= loanLimit) {
            balance += amount - 10.00;
        }
    }

    @Override
    public void withdraw(double amount){
        super.withdraw(amount); // Chamando o método da super classe, que no caso é Account, por meio do super.
        balance -= 2.0;
    }
}
