namespace LspLab;

public sealed class Pricing
{
    private readonly Dictionary<string, Func<int, int>> plans = new();

    public Pricing()
    {
        Register("STUDENT", c => (int)(c * 90L / 100));
        Register("PROFESSOR", c => (int)(c * 80L / 100));
        Register("ALUMNI", c => (int)(c * 85L / 100));
    }

    public void Register(string plan, Func<int, int> rule) => plans[plan] = rule;

    public int Price(string plan, int fee) =>
        plans.TryGetValue(plan, out var rule) ? rule(fee) : fee;
}
