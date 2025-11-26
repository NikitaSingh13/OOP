package Pillars;

// Covarient_ReturnType - before this concept we can't change the return type of overriden method
                        // but this concept introduced in java helps to change the return type of overriden method


class A{
    //the return type is A so we need to return 'this' 
    A show(){
        System.out.println("class A show method");
        return this; //this refers to the current object you can write 'this' or 'new A()' both are considered same
    }
}

class B extends A{
    @Override
    B show(){
        System.out.println("class B show method");
        return this;
    }
}

public class Covarient_ReturnType {
    public static void main(String[] args) {
        B r = new B();
        r.show();
    }
    
}
