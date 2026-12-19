namespace IspLab;

public sealed class Reservation
{
    public string Student { get; }
    public string Course { get; }
    public int Cents { get; }

    public Reservation(string student, string course, int cents)
    {
        Student = student;
        Course = course;
        Cents = cents;
    }
}
