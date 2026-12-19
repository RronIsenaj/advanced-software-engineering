namespace IspLab;

public static class Program
{
    static void Check(bool ok, string message)
    {
        if (!ok) throw new InvalidOperationException(message);
    }

    static string StudentScreen(IPortal access) =>
        access.Reserve(new Student("Student1", "STUDENT"));

    static int AdminScreen(IPortal access) => access.Count();

    public static void Main()
    {
        var card = new Card();
        var service = new ReservationService(card);
        var course = service.Course;
        var store = service.Store;
        var sms = service.Notifier;
        string first = StudentScreen(service);
        string second = service.Reserve(new Student("Student2", "STANDARD"));
        Console.WriteLine($"Student1 {first} Student2 {second} [{string.Join(", ", card.Charges)}]");
        Check(first == "CONFIRMED" && second == "FULL", "Kapaciteti");
        Check(card.Charges.SequenceEqual(new[] { 9000 }) && course.Seats == 0, "Pagesa");
        Check(store.Rows.Count == 1 && store.Rows[0].Student == "Student1", "Ruajtja");
        Check(sms.Messages.SequenceEqual(new[] {
            "Student1, Java Advanced u konfirmua për 90,00 €" }), "SMS");

        Check(AdminScreen(service) == 1, "Raporti");
        service.AddSeats(2);
        Check(course.Seats == 2, "Kapaciteti i ri");
        Console.WriteLine("Rezervime 1, vende 2");
        var studentOnly = new StudentOnly();
        Check(StudentScreen(studentOnly) == "TEST", "Ekrani");
        try
        {
            AdminScreen(studentOnly);
            throw new Exception("Pritej refuzim");
        }
        catch (NotSupportedException)
        {
            Console.WriteLine("StudentOnly nuk mbështet Count()");
        }
    }
}
