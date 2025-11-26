# STATIC METHOD ARE THE METHODS THAT ARE ONLY ACCESSIBLE TO THE CLASS 
# THEY ARE THE INSTANCE OF CLASS NOT RELATED TO OBJECTS AT ALL

class Car:
    def __init__(self, model):
        self.model = model
    
    @staticmethod  #decorators
    def StaticMethod():
        print(f"hello baby")

obj = Car("toyota")

obj.StaticMethod()