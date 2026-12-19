from payment_port import PaymentPort


class Card(PaymentPort):
    def __init__(self):
        self.charges = []

    def charge(self, cents: int) -> bool:
        if cents <= 0:
            return False
        self.charges.append(cents)
        return True
