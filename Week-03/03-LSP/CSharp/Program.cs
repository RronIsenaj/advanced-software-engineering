namespace LspLab;

public static class Program
{
    static void Check(bool ok, string message)
    {
        if (!ok) throw new InvalidOperationException(message);
    }

    static int CheckContract(IPaymentPort port)
    {
        int errors = 0;
        foreach (int cents in new List<int> { 9000, 1, 99, 100, 0, -1 })
        {
            bool expected = cents > 0;
            bool actual = port.Charge(cents);
            if (actual != expected) errors++;
            string label = actual == expected ? "OK" : "SHKELJE";
            Console.WriteLine($"{port.GetType().Name} {cents} {expected} {actual} {label}");
        }
        return errors;
    }

    public static void Main()
    {
        var card = new Card();
        var service = new ReservationService(card);
        string first = service.Reserve(new Student("Student1", "STUDENT"));
        string second = service.Reserve(new Student("Student2", "STANDARD"));
        Console.WriteLine($"Student1 {first} Student2 {second} [{string.Join(", ", card.Charges)}]");
        Check(first == "CONFIRMED" && second == "FULL", "Kapaciteti");
        Check(card.Charges.SequenceEqual(new[] { 9000 }) && service.Course.Seats == 0, "Pagesa");
        Check(service.Store.Rows.Count == 1 && service.Store.Rows[0].Student == "Student1", "Ruajtja");
        Check(service.Notifier.Messages.SequenceEqual(new[] {
            "Student1, Java Advanced u konfirmua për 90,00 €" }), "SMS");

        int errors = CheckContract(new Card()) + CheckContract(new Voucher());
        Console.WriteLine($"Shkelje në rastet e provuara {errors}");
        var grant = new ReservationService(new Voucher());
        grant.Pricing.Register("GRANT", fee => 1);
        string result = grant.Reserve(new Student("Student2", "GRANT"));
        Console.WriteLine($"Student2 {result} vende {grant.Course.Seats} " +
            $"rezervime {grant.Store.Rows.Count} SMS {grant.Notifier.Messages.Count}");
        Check(errors == 0, "Kontrata e pagesës");
        Check(result == "CONFIRMED" && grant.Course.Seats == 0 &&
            grant.Store.Rows.Count == 1 && grant.Store.Rows[0].Cents == 1 &&
            grant.Notifier.Messages.Count == 1, "Gjendja pas kuponit");
    }
}
