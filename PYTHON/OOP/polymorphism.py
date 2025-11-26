# class Car:
#     no_of_car_created = 0
#     def __init__(self, brand, model):
#         self.model  = model
#         self.brand = brand
#         Car.no_of_car_created=Car.no_of_car_created+1

#     def show(self):
#         print(f"hello car brand and model are {self.model} {self.brand}")

#     def fuel_type(self):
#         print(f"fuel type of car model {self.model} is ...")

# class ElectricCar(Car):
#     def __init__(self, model, brand, size):
#         super().__init__(brand, model)
#         self.size = size

#     def fuel_type(self, type):
#         return f"the type of fuel is {type}"


# myObj = ElectricCar("toyota", "corola", 1224)
# # myObj.fuel_type("")

# obj = Car("toyota", "corola")
# print(Car.no_of_car_created)


#------------------------------------------------------------------------------------------

# class Bird:
#     def speak(self):
#         pass

# class Parrot(Bird):
#     def speak(self):
#         print("parry doesn't wanna talk to u :|")

# class Penguin(Bird):
#     def speak(self):
#         print("pegu said shut the f*ck up :)")

# birds = [Parrot(), Penguin()]

# for bird in birds:
#     bird.speak()

#------------------------------------------------------------------------

class Device:
    def __init__(self, brand):
        self.brand = brand

class Phone(Device):
    def __init__(self, brand, model):
        super().__init__(brand)
        self.model = model

class Camera:
    def __init__(self, resolution):
        self.resolution = resolution

class Smartphone(Phone, Camera):
    def __init__(self, brand, model, resolution):
        Phone.__init__(self, brand, model)
        Camera.__init__(self, resolution)

technology_that_is_destroying_you = Smartphone("motorols", "g73", 50)
print(technology_that_is_destroying_you.model)