from abc import ABC, abstractmethod


class PaymentPort(ABC):
    @abstractmethod
    def charge(self, cents: int) -> bool:
        """Në këtë simulim çdo shumë pozitive pranohet."""
        ...
