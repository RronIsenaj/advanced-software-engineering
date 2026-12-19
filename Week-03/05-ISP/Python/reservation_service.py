from portal import Portal
from course import Course
from memory_store import MemoryStore
from payment_port import PaymentPort
from pricing import Pricing
from reservation import Reservation
from seats import Seats
from sms import Sms


class ReservationService(Portal):
    def __init__(self, payment: PaymentPort):
        self.payment = payment
        self.course = Course()
        self.pricing = Pricing()
        self.seats = Seats()
        self.store = MemoryStore()
        self.notifier = Sms()

    def reserve(self, student):
        if not self.seats.available(self.course):
            return "FULL"
        total = self.pricing.price(student.plan, self.course.fee)
        if not self.payment.charge(total):
            return "DECLINED"
        row = Reservation(student.name, self.course.title, total)
        self.seats.take(self.course)
        self.store.save(row)
        self.notifier.send(row)
        return "CONFIRMED"

    def count(self):
        return self.store.count()

    def add_seats(self, number):
        if number <= 0:
            raise ValueError("Kapacitet i pavlefshëm")
        self.course.seats += number
