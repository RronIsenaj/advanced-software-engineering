from abc import ABC, abstractmethod


class Portal(ABC):
    @abstractmethod
    def reserve(self, student):
        ...

    @abstractmethod
    def add_seats(self, number):
        ...

    @abstractmethod
    def count(self):
        ...
