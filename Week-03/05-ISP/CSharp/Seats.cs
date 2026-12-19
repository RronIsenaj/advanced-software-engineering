namespace IspLab;

public sealed class Seats
{
    public bool Available(Course course) => course.Seats > 0;
    public void Take(Course course) => course.Seats--;
}
