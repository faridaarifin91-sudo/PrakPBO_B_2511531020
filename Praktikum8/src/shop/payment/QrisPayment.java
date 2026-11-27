package shop.payment;

import shop.exception.InsufficientBalanceException;
import shop.exception.PaymentFailedException;

public class QrisPayment implements PaymentMethod {
    private final long balance;

    public QrisPayment(long balance) {
        this.balance = balance;
    }

    @Override
    public String name() {
        return "QRIS";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Saldo QRIS tidak mencukupi");
        }
    }
}