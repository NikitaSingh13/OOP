class Car:
    def __init__(self, brand, model):
        self.brand = brand
        self.model = model

    def full_name(self):
        return f"{self.brand} {self.model}"
    
class ElectricCar(Car):
    def __init__(self,brand, model, battery_size):
        # WE INHERITANTED THE ACCESS FROM SUPER CLASS SO THAT WE DON'T HAVE TO WRITE AGAIN
        super().__init__(brand, model)
        self.battery_size = battery_size


obj = ElectricCar("abc", "cde", "def")
print(obj.full_name())