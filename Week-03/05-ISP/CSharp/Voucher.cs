namespace IspLab;

public sealed class Voucher : IPaymentPort
{
    public bool Charge(int cents) => cents > 0;
}
