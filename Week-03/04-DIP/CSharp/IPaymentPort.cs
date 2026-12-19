namespace DipLab;

public interface IPaymentPort
{
    bool Charge(int cents);
}
