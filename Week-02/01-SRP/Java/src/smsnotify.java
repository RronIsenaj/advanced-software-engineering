
import java.util.ArrayList;
import java.util.List;

public class smsnotify {

    private final List<String> messages = new ArrayList<>();

    public void send(Reservation r) {
        messages.add(r.student() + ", " + r.course());
        messages.add("U konfirmua per " + euros(r.cents()));
    }

    private String euros(int cents) {
        return String.format("%.2f €", cents / 100.0);
    }
}
