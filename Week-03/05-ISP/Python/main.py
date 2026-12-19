from portal import Portal
from card import Card
from student_only import StudentOnly
from student import Student
from reservation_service import ReservationService


def check(ok, message):
    if not ok:
        raise AssertionError(message)


def student_screen(access: Portal):
    return access.reserve(Student("Student1", "STUDENT"))


def admin_screen(access: Portal):
    return access.count()


def main():
    card = Card()
    service = ReservationService(card)
    course = service.course
    store = service.store
    sms = service.notifier
    first = student_screen(service)
    second = service.reserve(Student("Student2", "STANDARD"))
    print("Student1", first, "Student2", second, card.charges)
    check(first == "CONFIRMED" and second == "FULL", "Kapaciteti")
    check(card.charges == [9000] and course.seats == 0, "Pagesa")
    check(len(store.rows) == 1 and store.rows[0].student == "Student1", "Ruajtja")
    check(sms.messages == ["Student1, Java Advanced u konfirmua për 90,00 €"], "SMS")

    check(admin_screen(service) == 1, "Raporti")
    service.add_seats(2)
    check(course.seats == 2, "Kapaciteti i ri")
    print("Rezervime 1, vende 2")
    student_only = StudentOnly()
    check(student_screen(student_only) == "TEST", "Ekrani")
    try:
        admin_screen(student_only)
    except NotImplementedError:
        print("StudentOnly nuk mbështet count()")
    else:
        raise AssertionError("Pritej refuzim")


if __name__ == "__main__":
    main()
