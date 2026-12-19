package lab;

import java.util.*;
import static lab.DIPPara.euros;

class Sms {
    final List<String> messages = new ArrayList<>();

    public void send(Reservation r) {
        messages.add(r.student() + ", " + r.course()
            + " u konfirmua për " + euros(r.cents()));
    }
}
