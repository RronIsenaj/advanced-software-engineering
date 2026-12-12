import java.util.List;

public class ReservationTest {
    static void check(boolean ok, String field) {
        if (!ok) throw new AssertionError(field);
    }

    @SuppressWarnings("unchecked")
    static List<String> messages(ReservationService service) {
        try {
            java.lang.reflect.Field field = ReservationService.class.getDeclaredField("messages");
            field.setAccessible(true);
            return (List<String>) field.get(service);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }

    public static void main(String[] args) {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Ana", "STUDENT")).equals("CONFIRMED"), "Ana");
        check(course.seats == 0, "Kapaciteti");
        check(service.reserve(new Student("Ben", "STANDARD")).equals("FULL"), "Ben");
        check(course.seats == 0 && service.rows.size() == 1, "Rezervimet");
        Reservation r = service.rows.get(0);
        check(r.student.equals("Ana") && r.course.equals(course.title) && r.cents == 9000, "Rezervimi");
        check(service.charges.equals(List.of(9000)), "Pagesat");
        check(messages(service).equals(List.of("Ana, Java Advanced u konfirmua për 90,00 €")), "SMS");
        System.out.println("OK");
    }
}
