namespace LspLab;

public sealed class MemoryStore
{
    public List<Reservation> Rows { get; } = new();
    public void Save(Reservation row) => Rows.Add(row);
}
