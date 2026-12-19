namespace IspLab;

public interface IPaymentPort
{
    bool Charge(int cents);
}
