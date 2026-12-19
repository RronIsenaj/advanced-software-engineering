package lab;

class Seats {
    boolean available(Course c) { return c.seats > 0; }
    void take(Course c) { c.seats--; }
}
