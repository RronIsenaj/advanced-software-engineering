namespace LspLab;

public sealed class Card : IPaymentPort
{
    public List<int> Charges { get; } = new();

    public bool Charge(int cents)
    {
        if (cents <= 0) return false;
        Charges.Add(cents);
        return true;
    }
}
