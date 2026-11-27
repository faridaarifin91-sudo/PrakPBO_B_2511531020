package shop.testdouble;

import shop.exception.PaymentFailedException;
import shop.payment.PaymentMethod;

public class FakePaymentMethod implements PaymentMethod {
    private long paidAmount;
    private long lastAmount;
    private int payCount;

    public FakePaymentMethod() {
    }

    @Override
    public String name() {
        return "FAKE";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        this.lastAmount = amount;
        this.paidAmount += amount;
        this.payCount++;
    }

    public long getPaidAmount() {
        return paidAmount;
    }

    public long getLastAmount() {
        return lastAmount;
    }

    public int getPayCount() {
        return payCount;
    }
}