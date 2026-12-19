from portal import Portal


class StudentOnly(Portal):
    def reserve(self, student):
        return "TEST"

    def add_seats(self, number):
        raise NotImplementedError()

    def count(self):
        raise NotImplementedError()
