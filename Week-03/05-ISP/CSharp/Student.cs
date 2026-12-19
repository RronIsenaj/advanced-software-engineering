namespace IspLab;

public sealed class Student
{
    public string Name { get; }
    public string Plan { get; }

    public Student(string name, string plan)
    {
        Name = name;
        Plan = plan;
    }
}
