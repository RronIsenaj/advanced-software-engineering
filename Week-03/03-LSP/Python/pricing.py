from typing import Callable


class Pricing:
    def __init__(self):
        self.plans = {}
        self.register("STUDENT", lambda c: c * 90 // 100)
        self.register("PROFESSOR", lambda c: c * 80 // 100)
        self.register("ALUMNI", lambda c: c * 85 // 100)

    def register(self, plan: str, rule: Callable[[int], int]):
        self.plans[plan] = rule

    def price(self, plan, fee):
        return self.plans.get(plan, lambda c: c)(fee)
