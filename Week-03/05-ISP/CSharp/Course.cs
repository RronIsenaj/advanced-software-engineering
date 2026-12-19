namespace IspLab;

public sealed class Course
{
    public string Title { get; } = "Java Advanced";
    public int Fee { get; } = 10_000;
    public int Seats { get; set; } = 1;
}
