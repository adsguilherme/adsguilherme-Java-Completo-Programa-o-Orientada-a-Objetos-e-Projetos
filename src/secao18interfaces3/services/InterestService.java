package secao18interfaces3.services;

import java.security.InvalidParameterException;

public interface InterestService {

    double getInterestRate();

    //double payment(double amount, int months);

    default double payment(double amount, int months) { // uso do default
        if (months < 1) {
            throw new InvalidParameterException("Months must be greater than zero");
        }
        return amount * Math.pow(1.0 + getInterestRate() / 100.0, months);
    }

}
