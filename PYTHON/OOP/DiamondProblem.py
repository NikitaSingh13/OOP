class A:
    def show(self):
        print("A message......")

class B(A):
    def show(self):
        print("B message......")

class C(A):
    def show(self):
        print("C message......")

class D(B, C):
    pass

diamond = D()
print(diamond.show())
