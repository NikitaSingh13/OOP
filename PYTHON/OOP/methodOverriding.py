class vehicle:
    def start(self):
        print("starting msg !!")

class Car(vehicle):
    def start(self):
        super().start()
        print("diff startingh msg !! ")

vroom = Car()
print(vroom.start())


