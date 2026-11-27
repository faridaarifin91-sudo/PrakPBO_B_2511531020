package shop.testdouble;

import shop.discount.DiscountStrategy;
import shop.discount.GoldMemberDiscount;
import shop.exception.PaymentFailedException;

public class FakeCheckoutDemo {
    public static void main(String[] args) throws PaymentFailedException {
        FakePaymentMethod fakePayment = new FakePaymentMethod();
        DiscountStrategy goldDiscount = new GoldMemberDiscount(10);

        long subtotal1 = 100_000L;
        long total1 = subtotal1 - goldDiscount.discountFor(subtotal1);
        fakePayment.pay(total1);
        System.out.println("Transaksi 1 (Gold 10%) -> LastAmount: " + fakePayment.getLastAmount()
                + ", TotalPaid: " + fakePayment.getPaidAmount()
                + ", Count: " + fakePayment.getPayCount());

        long subtotal2 = 200_000L;
        long total2 = subtotal2 - goldDiscount.discountFor(subtotal2);
        fakePayment.pay(total2);
        System.out.println("Transaksi 2 (Gold 10%) -> LastAmount: " + fakePayment.getLastAmount()
                + ", TotalPaid: " + fakePayment.getPaidAmount()
                + ", Count: " + fakePayment.getPayCount());
    }
}