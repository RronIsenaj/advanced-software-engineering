namespace IspLab;

public sealed class ReservationService : IPortal
{
    private readonly IPaymentPort payment;
    private readonly Seats seats = new();
    public Course Course { get; } = new();
    public Pricing Pricing { get; } = new();
    public MemoryStore Store { get; } = new();
    public Sms Notifier { get; } = new();

    public ReservationService(IPaymentPort payment)
    {
        this.payment = payment;
    }

    public string Reserve(Student student)
    {
        if (!seats.Available(Course)) return "FULL";
        int total = Pricing.Price(student.Plan, Course.Fee);
        if (!payment.Charge(total)) return "DECLINED";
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
