package com.wipro.bank.main;

import com.wipro.bank.service.BankService;

public class MainClass {
    public static void main(String[] args) {
        BankService service = new BankService();

        System.out.println("Test Case 1\n ");
        service.calculate(1000, 5, 30, "male");

    
        System.out.println("Test Case 2 \n");
        service.calculate(2000, 10, 28, "female");

        System.out.println("Test Case 3 \n");
        service.calculate(5000, 5, 45, "male");

        System.out.println("Test Case 4\n ");
        service.calculate(3000, 10, 35, "female");

        System.out.println("Test Case 5 \n");
        service.calculate(1500, 5, 25, "male");
    }
}

