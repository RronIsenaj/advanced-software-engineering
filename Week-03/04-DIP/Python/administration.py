from abc import ABC, abstractmethod


class Administration(ABC):
    @abstractmethod
    def add_seats(self, number):
        ...

    @abstractmethod
    def count(self):
        ...
