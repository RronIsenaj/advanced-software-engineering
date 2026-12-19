from abc import ABC, abstractmethod


class PaymentPort(ABC):
    @abstractmethod
    def charge(self, cents: int) -> bool:
        """Kthen True vetëm nëse ofruesi e miraton pagesën."""
        ...
