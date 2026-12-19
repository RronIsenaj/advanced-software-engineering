class Seats:
    def available(self, course):
        return course.seats > 0

    def take(self, course):
        course.seats -= 1
