namespace IspLab;

public interface IPortal
{
    string Reserve(Student student);
    void AddSeats(int number);
    int Count();
}
