package com.wipro.atm.web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.wipro.atm.bean.ATMTransactionBean;
import com.wipro.atm.service.ATMService;
import com.wipro.atm.util.InvalidPINException;

public class ATMServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ATMService service = new ATMService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String accNo = request.getParameter("accountNumber");
        String pin = request.getParameter("pin");

        ATMTransactionBean bean = new ATMTransactionBean(accNo, pin, 5000.0); // default balance

        try {
            if (service.authenticate(bean)) {
                double balance = service.checkBalance(bean);
                response.getWriter().println("Login Successful! Balance: " + balance);
            }
        } catch (InvalidPINException e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
