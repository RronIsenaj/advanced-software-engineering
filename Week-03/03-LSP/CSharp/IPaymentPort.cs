namespace LspLab;

public interface IPaymentPort
{
    bool Charge(int cents);
}
