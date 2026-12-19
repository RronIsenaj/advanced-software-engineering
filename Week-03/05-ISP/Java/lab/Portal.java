package lab;

interface Portal {
    String reserve(Student student);
    void addSeats(int number);
    int count();
}
