
package lab;

import java.util.*;
import java.util.function.IntUnaryOperator;

public class LspLab {

    static final Student Student1 = new Student("Student1", "STUDENT");

    static String euros(int cents) {
        return String.format(Locale.ROOT, "%d,%02d €",
                cents / 100, cents % 100);
    }

    static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }

    static Pricing configure() {
        Pricing p = new Pricing();
        p.register("STUDENT", c -> c * 90 / 100);
        p.register("PROFESSOR", c -> c * 80 / 100);
        p.register("ALUMNI", c -> c * 85 / 100);
        return p;
    }

    // LSP: kontrata e njejte per cdo metode pagese
    interface PaymentPort {
        boolean charge(int cents);
    }

    // Implementimi i pageses me kartele
    static class Card implements PaymentPort {
        final List<Integer> charges = new ArrayList<>();

        @Override
        public boolean charge(int cents) {
            if (cents <= 0) return false;

            charges.add(cents);
            return true;
        }
    }

    // Implementimi i pageses me kupon
    static class Voucher implements PaymentPort {
        final List<Integer> charges = new ArrayList<>();

        @Override
        public boolean charge(int cents) {
            if (cents <= 0) return false;

            charges.add(cents);
            return true;
        }
    }

    // Strategjia e cmimeve
    static class Pricing {
        private final Map<String, IntUnaryOperator> discounts =
                new HashMap<>();

        void register(String category, IntUnaryOperator strategy) {
            discounts.put(
                    Objects.requireNonNull(category),
                    Objects.requireNonNull(strategy)
            );
        }

        int calculate(String category, int cents) {
            if (cents < 0) {
                throw new IllegalArgumentException(
                        "Cmimi nuk mund te jete negativ"
                );
            }

            IntUnaryOperator strategy =
                    discounts.getOrDefault(category, c -> c);

            int result = strategy.applyAsInt(cents);

            if (result < 0) {
                throw new IllegalArgumentException(
                        "Strategjia nuk mund te ktheje cmim negativ"
                );
            }

            return result;
        }
    }

    record Student(String name, String category) {}

    record Reservation(String student, String course, int cents) {}

    static class Course {
        final String name = "Java Advanced";
        final int priceCents = 10000;
        int seats = 1;
    }

    static class ReservationStore {
        final List<Reservation> rows = new ArrayList<>();

        void save(Reservation reservation) {
            rows.add(reservation);
        }

        int count() {
            return rows.size();
        }
    }

    static class Notifier {
        final List<String> messages = new ArrayList<>();

        void send(String message) {
            messages.add(message);
        }
    }

    // Service varet nga abstraksioni PaymentPort,
    // jo nga Card ose Voucher.
    static class ReservationService {

        final PaymentPort payment;
        final Course course = new Course();
        final Pricing pricing = configure();
        final ReservationStore store = new ReservationStore();
        final Notifier notifier = new Notifier();

        ReservationService(PaymentPort payment) {
            this.payment = Objects.requireNonNull(payment);
        }

        String reserve(Student student) {

            if (course.seats <= 0) {
                return "FULL";
            }

            int amount = pricing.calculate(
                    student.category(),
                    course.priceCents
            );

            // Pagesa duhet te jete e suksesshme
            // para ndryshimit te gjendjes.
            if (!payment.charge(amount)) {
                return "PAYMENT_FAILED";
            }

            course.seats--;

            Reservation reservation = new Reservation(
                    student.name(),
                    course.name,
                    amount
            );

            store.save(reservation);

            notifier.send(
                    student.name() + ", " + course.name
                    + " u konfirmua për " + euros(amount)
            );

            return "CONFIRMED";
        }
    }

    static int checkContract(PaymentPort port) {
        int errors = 0;

        for (int c : List.of(9000, 1, 99, 100, 0, -1)) {
            boolean expected = c > 0;
            boolean actual = port.charge(c);

            if (actual != expected) errors++;

            System.out.printf(
                    "%-8s %5d centë  pritet %-5b  rezultati %-5b  %s%n",
                    port.getClass().getSimpleName(),
                    c,
                    expected,
                    actual,
                    actual == expected ? "OK" : "SHKELJE"
            );
        }

        return errors;
    }

    public static void main(String[] args) {

        Card card = new Card();

        ReservationService service =
                new ReservationService(card);

        Course course = service.course;
        List<Reservation> rows = service.store.rows;
        List<String> messages = service.notifier.messages;
        List<Integer> charges = card.charges;

        System.out.println("Java Advanced   100,00 €   1 vend i lirë");

        String first = service.reserve(Student1);

        check(first.equals("CONFIRMED"), "Rezervimi i Student1");

        System.out.println(first + "   " + messages.get(0));

        String second = service.reserve(
                new Student("Student2", "STANDARD")
        );

        System.out.println(
                "Student2   " + second
                + "   vende të lira " + course.seats
        );

        check(second.equals("FULL") && course.seats == 0,
                "Kapaciteti");

        check(charges.equals(List.of(9000)),
                "Duhet vetëm një pagesë prej 90 €");

        check(rows.equals(List.of(
                new Reservation("Student1", "Java Advanced", 9000)
        )), "Ruajtja");

        check(messages.equals(List.of(
                "Student1, Java Advanced u konfirmua për 90,00 €"
        )), "SMS");

        int cardErrors = checkContract(new Card());
        int voucherErrors = checkContract(new Voucher());

        System.out.println(
                "Shkelje në rastet e provuara "
                + (cardErrors + voucherErrors)
        );

        // Testimi i kuponit
        ReservationService grant =
                new ReservationService(new Voucher());

        grant.pricing.register("GRANT", c -> 1);

        String result = grant.reserve(
                new Student("Student2", "GRANT")
        );

        System.out.println(
                "Student2 me kupon, 0,01 €  "
                + result
                + ", vende të lira "
                + grant.course.seats
        );

        System.out.println(
                "Rezervime " + grant.store.count()
                + ", SMS " + grant.notifier.messages.size()
        );

        check(cardErrors + voucherErrors == 0,
                "Kontrata e pagesës");

        check(
                result.equals("CONFIRMED")
                && grant.course.seats == 0
                && grant.store.count() == 1
                && grant.store.rows.get(0).cents() == 1
                && grant.notifier.messages.size() == 1,
                "Gjendja pas kuponit"
        );

        System.out.println("\nALL TESTS PASSED");
    }
}
