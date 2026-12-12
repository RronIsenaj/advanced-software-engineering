public class Main {
    public static void main(String[] args) {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        System.out.println("Ana " + service.reserve(new Student("Ana", "STUDENT")));
        System.out.println("Ben " + service.reserve(new Student("Ben", "STANDARD")));
        System.out.println(service.getMessages().get(0));
        System.out.println("Pagesat në centë " + service.charges);
        System.out.println("Vende të lira " + course.seats);
    }
}
