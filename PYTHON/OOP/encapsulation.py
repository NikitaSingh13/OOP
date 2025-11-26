# self.__brand 
# using two underscore before anything makes them privat in python
# use getter and setter method in encpsulation

class Car:
    def __init__(self, brand, model):
        self.__brand=brand
        self.model = model

    def get_brand(self):
        return self.__brand
    
    def fullName(self):
        return f"{self.brand} {self.model}"

my_car = Car("Toyota", "corola")
print(my_car.get_brand())