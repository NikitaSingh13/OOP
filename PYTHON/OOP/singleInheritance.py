# class Animal:
#     def __init__(self, name, species):
#         self.name = name
#         self.species = species

# class Dog(Animal):
#     def __init__(self, name, species, breed):
#         super().__init__(name, species)
#         self.breed = breed

#     def __str__(self):
#         return f"{self.name} is a dog of specie {self.species}, and breed {self.breed}"
    
#     def bark(self):
#         return f"{self.name} barks woof woof!"

# dog = Dog("tommy", "abc", "xyz")
# print(dog.bark())

# -------------------------------------------------------------------------------------------------------

class Shape:
    def __init__(self, color):
        self.color=color

class Circle(Shape):
    def __init__(self,color, radius):
        super().__init__(color)
        self.radius = radius

    def area(self):
        return 3.14*self.radius*self.radius

gola = Circle("red", 5)
print(gola.area())
