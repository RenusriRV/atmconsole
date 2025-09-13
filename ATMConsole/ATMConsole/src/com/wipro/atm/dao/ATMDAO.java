package com.wipro.atm.dao;

import com.wipro.atm.bean.ATMTransactionBean;

public class ATMDAO {
    // Mock validation (in real life, DB lookup)
    public boolean validate(ATMTransactionBean bean) {
        // Example: hardcoded PIN check
        return "1234".equals(bean.getPin());
    }

    public double getBalance(ATMTransactionBean bean) {
        return bean.getBalance();
    }

    public double withdraw(ATMTransactionBean bean, double amount) {
        if (bean.getBalance() >= amount) {
            bean.setBalance(bean.getBalance() - amount);
            return bean.getBalance();
        } else {
            return -1; // insufficient balance
        }
    }
}
