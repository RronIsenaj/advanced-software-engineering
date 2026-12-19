package lab;

class ReservationService {
    final Course course = new Course();
    final Seats seats = new Seats();
    final Pricing pricing = LspLab.configure();
    final MemoryStore store = new MemoryStore();
    final Sms notifier = new Sms();
    final PaymentPort payment;

    ReservationService(PaymentPort payment) {
        this.payment = payment;
    }

    public String reserve(Student s) {
        if (!seats.available(course)) return "FULL";
        int amountInCents = pricing.price(s.plan(), course.fee);
        if (!payment.charge(amountInCents)) return "DECLINED";

        Reservation r = new Reservation(s.name(), course.title, amountInCents);
        seats.take(course);
        store.save(r);
        notifier.send(r);
        return "CONFIRMED";
    }
}
