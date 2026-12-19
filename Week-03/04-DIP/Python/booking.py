from abc import ABC, abstractmethod


class Booking(ABC):
    @abstractmethod
    def reserve(self, student):
        ...
