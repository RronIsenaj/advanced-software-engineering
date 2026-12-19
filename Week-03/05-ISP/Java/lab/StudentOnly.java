package lab;

class StudentOnly implements Portal {
    public String reserve(Student s) { return "TEST"; }
    public void addSeats(int n) {
        throw new UnsupportedOperationException();
    }
    public int count() {
        throw new UnsupportedOperationException();
    }
}
