package com.wipro.atm.service;

import com.wipro.atm.bean.ATMTransactionBean;
import com.wipro.atm.dao.ATMDAO;
import com.wipro.atm.util.InvalidPINException;

public class ATMService {
    private ATMDAO dao = new ATMDAO();

    public boolean authenticate(ATMTransactionBean bean) throws InvalidPINException {
        if (!dao.validate(bean)) {
            throw new InvalidPINException("Invalid PIN entered!");
        }
        return true;
    }

    public double checkBalance(ATMTransactionBean bean) {
        return dao.getBalance(bean);
    }

    public double withdrawAmount(ATMTransactionBean bean, double amount) {
        return dao.withdraw(bean, amount);
    }
}
