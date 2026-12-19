package lab;

import java.util.*;

final class Student {
    private final String name;
    private final String plan;

    Student(String name, String plan) {
        this.name = name;
        this.plan = plan;
    }

    public String name() { return name; }

    public String plan() { return plan; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return Objects.equals(name, other.name)
            && Objects.equals(plan, other.plan);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, plan);
    }
}
