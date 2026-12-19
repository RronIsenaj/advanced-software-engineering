from card import Card
from voucher import Voucher
from student import Student
from reservation_service import ReservationService


def check(ok, message):
    if not ok:
        raise AssertionError(message)


def check_contract(port):
    errors = 0
    for cents in [9000, 1, 99, 100, 0, -1]:
        expected = cents > 0
        actual = port.charge(cents)
        valid = actual == expected
        print(type(port).__name__, cents, expected, actual, "OK" if valid else "SHKELJE")
        errors += int(not valid)
    return errors


def main():
    card = Card()
    service = ReservationService(card)
    first = service.reserve(Student("Student1", "STUDENT"))
    second = service.reserve(Student("Student2", "STANDARD"))
    print("Student1", first, "Student2", second, card.charges)
    check(first == "CONFIRMED" and second == "FULL", "Kapaciteti")
    check(card.charges == [9000] and service.course.seats == 0, "Pagesa")
    check(len(service.store.rows) == 1 and service.store.rows[0].student == "Student1", "Ruajtja")
    check(service.notifier.messages == ["Student1, Java Advanced u konfirmua për 90,00 €"], "SMS")

    errors = check_contract(Card()) + check_contract(Voucher())
    print("Shkelje në rastet e provuara", errors)
    grant = ReservationService(Voucher())
    grant.pricing.register("GRANT", lambda fee: 1)
    result = grant.reserve(Student("Student2", "GRANT"))
    print("Student2", result, "vende", grant.course.seats,
          "rezervime", len(grant.store.rows), "SMS", len(grant.notifier.messages))
    check(errors == 0, "Kontrata e pagesës")
    check(result == "CONFIRMED" and grant.course.seats == 0
          and len(grant.store.rows) == 1 and grant.store.rows[0].cents == 1
          and len(grant.notifier.messages) == 1, "Gjendja pas kuponit")


if __name__ == "__main__":
    main()
