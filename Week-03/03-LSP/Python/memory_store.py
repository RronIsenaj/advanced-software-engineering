class MemoryStore:
    def __init__(self):
        self.rows = []

    def save(self, reservation):
        self.rows.append(reservation)
