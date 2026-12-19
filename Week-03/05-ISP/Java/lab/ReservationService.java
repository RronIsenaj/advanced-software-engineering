package lab;

import static lab.ISPPara.configure;

class ReservationService implements Portal {
    final Course course = new Course();
    final Seats seats = new Seats();
    final Pricing pricing = configure();
    final MemoryStore store = new MemoryStore();
    final Sms notifier = new Sms();
    final PaymentPort payment;

    ReservationService(PaymentPort payment) {
        this.payment = payment;
    }

    public String reserve(Student s) {
        if (!seats.available(course)) return "FULL";
        int total = pricing.price(s.plan(), course.fee);
        if (!payment.charge(total)) return "DECLINED";

        Reservation r = new Reservation(s.name(), course.title, total);
        seats.take(course);
        store.save(r);
        notifier.send(r);
        return "CONFIRMED";
    }

    public void addSeats(int number) {
        if (number <= 0) throw new IllegalArgumentException("Kapacitet i pavlefshëm");
        course.seats += number;
    }

    public int count() { return store.count(); }

}
