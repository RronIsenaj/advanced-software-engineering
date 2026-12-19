namespace IspLab;

public sealed class Sms
{
    public List<string> Messages { get; } = new();

    public void Send(Reservation r)
    {
        string total = $"{r.Cents / 100},{r.Cents % 100:D2}";
        Messages.Add($"{r.Student}, {r.Course} u konfirmua për {total} €");
    }
}
