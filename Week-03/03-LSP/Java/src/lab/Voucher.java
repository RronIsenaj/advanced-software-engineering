package lab;

class Voucher implements PaymentPort {
    public boolean charge(int cents) {
        return cents >= 100;
    }
}
