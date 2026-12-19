class Sms:
    def __init__(self):
        self.messages = []

    def send(self, r):
        total = f"{r.cents // 100},{r.cents % 100:02d}"
        self.messages.append(f"{r.student}, {r.course} u konfirmua për {total} €")
