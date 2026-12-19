package lab;

import java.util.*;

final class Reservation {
    private final String student;
    private final String course;
    private final int cents;

    Reservation(String student, String course, int cents) {
        this.student = student;
        this.course = course;
        this.cents = cents;
    }

    public String student() { return student; }

    public String course() { return course; }

    public int cents() { return cents; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Reservation)) return false;
        Reservation other = (Reservation) obj;
        return Objects.equals(student, other.student)
            && Objects.equals(course, other.course)
            && Objects.equals(cents, other.cents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, course, cents);
    }
}
