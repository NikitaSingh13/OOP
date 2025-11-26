class Animal:
    pass

class Cat(Animal):
    pass

animal = Animal()
cat = Cat()

print(isinstance(cat,Animal))
print(isinstance(cat,Cat))
print(isinstance(animal,Animal))
print(isinstance(animal, Cat))