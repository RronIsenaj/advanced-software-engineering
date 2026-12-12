
import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private final Course course;
    private final smsnotify smsNotify;
    private final List<String> messages = new ArrayList<>();

    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();

    public ReservationService(Course course) {
        this.course = course;
        this.smsNotify = new smsnotify();
    }

    public String reserve(Student s) {
        if (course.seats <= 0) {
            return "FULL";
        }

        int total = course.fee;

        charges.add(total);
        course.seats--;

        Reservation reservation =
                new Reservation(s.name, course.title, total);

        rows.add(reservation);

        smsNotify.send(reservation);
        messages.add("Reservation confirmed for " + s.name + " in " + course.title);

        return "CONFIRMED";
    }

    public List<String> getMessages() {
        return messages;
    }
}
