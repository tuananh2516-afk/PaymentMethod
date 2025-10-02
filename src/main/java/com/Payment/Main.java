package com.Payment;

public class Main {
    public static void main(String[] args) {
        Order o1 = new Order("An", 200000.0, new CreditCardPayment());
        o1.checkout();
        
        Order o2 = new Order("Bình", 150000.0, new PayPalPayment());        
        o2.checkout();

        Order o3 = new Order("Chi", 100000.0, new CashPayment());        
        o3.checkout();

        Order o4 = new Order("Dũng", 300000.0, new MoMoPayment());        
        o4.checkout();
    }
}
