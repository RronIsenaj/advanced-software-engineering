from payment_port import PaymentPort


class Voucher(PaymentPort):
    def charge(self, cents: int) -> bool:
        return cents >= 100
