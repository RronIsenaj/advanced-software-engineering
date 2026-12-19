namespace DipLab;

public sealed class ReservationService : IBooking, IAdministration
{
    public Card Payment { get; } = new();
    private readonly Seats seats = new();
    public Course Course { get; } = new();
    public Pricing Pricing { get; } = new();
    public MemoryStore Store { get; } = new();
    public Sms Notifier { get; } = new();

    public string Reserve(Student student)
    {
        if (!seats.Available(Course)) return "FULL";
        int total = Pricing.Price(student.Plan, Course.Fee);
        if (!Payment.Charge(total)) return "DECLINED";
        var row = new Reservation(student.Name, Course.Title, total);
        seats.Take(Course);
        Store.Save(row);
        Notifier.Send(row);
        return "CONFIRMED";
    }

    public int Count() => Store.Count();

    public void AddSeats(int number)
    {
        if (number <= 0) throw new ArgumentOutOfRangeException(nameof(number));
        Course.Seats += number;
    }
}
