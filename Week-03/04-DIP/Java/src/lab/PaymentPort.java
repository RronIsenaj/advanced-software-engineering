package lab;

// Refuzimi është i lejueshëm edhe për një shumë pozitive.
interface PaymentPort {
    boolean charge(int cents);
}
