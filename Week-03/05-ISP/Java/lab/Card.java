package lab;

import java.util.*;

class Card implements PaymentPort {
    final List<Integer> charges = new ArrayList<>();

    public boolean charge(int cents) {
        if (cents <= 0) return false;
        charges.add(cents);
        return true;
    }
}
