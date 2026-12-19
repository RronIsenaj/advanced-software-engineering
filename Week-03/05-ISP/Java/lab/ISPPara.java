package lab;

import java.util.*;

// Shembull i pavarur. Të dhënat jetojnë vetëm gjatë ekzekutimit.
public class ISPPara {

    static final Student Student1 = new Student("Student1", "STUDENT");

    static String euros(int cents) {
        return String.format(Locale.ROOT, "%d,%02d €", cents / 100, cents % 100);
    }

    static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }

    static Pricing configure() {
        Pricing p = new Pricing();
        p.register("STUDENT", c -> (int)(c * 90L / 100));
        p.register("PROFESSOR", c -> (int)(c * 80L / 100));
        p.register("ALUMNI", c -> (int)(c * 85L / 100));
        return p;
    }

    static String studentScreen(Portal access) {
        return access.reserve(Student1);
    }

    static int adminScreen(Portal access) {
        return access.count();
    }

    public static void main(String[] args) {
        Card card = new Card();
        ReservationService service = new ReservationService(card);
        Course course = service.course;
        Pricing pricing = service.pricing;
        List<Reservation> rows = service.store.rows;
        List<String> messages = service.notifier.messages;
        List<Integer> charges = card.charges;

        System.out.println("Java Advanced   100,00 €   1 vend i lirë");
        String first = studentScreen(service);
        check(first.equals("CONFIRMED"), "Rezervimi i Student1");
        System.out.println(first + "   " + messages.get(0));
        String second = service.reserve(new Student("Student2", "STANDARD"));
        System.out.println("Student2   " + second + "   vende të lira " + course.seats);
        check(second.equals("FULL") && course.seats == 0, "Kapaciteti");
        check(charges.equals(List.of(9000)), "Duhet vetëm një pagesë prej 90 €");
        check(rows.equals(List.of(new Reservation("Student1", "Java Advanced", 9000))), "Ruajtja");
        check(messages.equals(List.of("Student1, Java Advanced u konfirmua për 90,00 €")), "SMS");

        check(adminScreen(service) == 1, "Raporti i administratorit");
        service.addSeats(2);
        check(course.seats == 2, "Shtimi i vendeve");
        System.out.println("Administratori sheh 1 rezervim dhe shton 2 vende.");
        Portal studentOnly = new StudentOnly();
        check(studentScreen(studentOnly).equals("TEST"), "Prova e ekranit");
        try {
            adminScreen(studentOnly);
            throw new AssertionError("Pritej gabim");
        } catch (UnsupportedOperationException expected) {
            System.out.println("Portal premton count(), por objekti provues nuk e mbështet.");
        }
    }
}
