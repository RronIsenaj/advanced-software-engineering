package lab;

import java.util.*;

class Sms {
    final List<String> messages = new ArrayList<>();

    public void send(Reservation r) {
        messages.add(r.student() + ", " + r.course()
            + " u konfirmua për " + LspLab.euros(r.cents()));
    }
}
