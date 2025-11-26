# class Walker:
#     def walk(self):
#         print(f"walk bitch")
    
# class Runner:
#     def run(self):
#         return f"run bitches!"
    
# class Athelete(Walker, Runner):
#     ''' use pass method when you don't have anythings to write in the code
#     pass
#     '''

#     def __init__(self, training_hrs):
#         self.training_hrs = training_hrs

#     def train(self):
#         return f"you bitch you trained for {self.training_hrs} hours"

#     def walk(self):
#         super().walk()
#         print(f"run independently you athelete mf don't use the walker function")

# mf = Athelete(5)
# print(mf.train())

#--------------------------------------------------------------------------------------------------

# class Person:
#     def __init__(self, name):
#         self.name= name

# class Employee:
#     def __init__(self, id):
#         self.id = id

# class Manager(Person, Employee):
#     def __init__(self, name, id):
#         #if two class inherited them super only knows the first class
#         super().__init__(name)
#         #all other class will be called with their names
#         Employee.__init__(self, id)

# bitch = Manager("trade india bitch whom i hate", 69)
# print(bitch.id)

#-------------------------------------------------------------------------------------------

# class Flyer:
#     def fly(self):
#         print("fly fly felyyyyyyyyyyyyyyyyyyy")

# class Swimmer:
#     def swin(self):
#         print("swim swim swimmmmmmmmmmmmmmmm")

# class Superhero(Flyer, Swimmer):
#     pass

# tanjiro = Superhero()
# print(tanjiro.fly())

#----------------------------------------------------------------------------


class Base1:
    def __init__(self, a):
        self.a = a
class Base2:
    def __init__(self, b):
        self.b = b
class derived(Base1, Base2):
    def __init__(self, a, b, c):
        super().__init__(a)
        Base2.__init__(self, b)
        self.c = c
