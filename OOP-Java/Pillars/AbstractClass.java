package Pillars;
// Abstract class- A class that contains the abstract keyword in its declaration is called abstract class.
// we can't create object for abstract class but we can create reference for object of the class
//we cn have constructors in the abstract class

//it may or may not contain abstract method
//to use an abstract class u have to inherit from super class(abstract class always a super class that can be inherited by non abstract sub classes and can be ysed)
// #when to declare any class as abstract : 1) if it has any method that has partial implementation(can or can not be abstract class)
                                        // 2) it contains any abstract method(compulsory make it abstract class)

abstract class Animal{

    Animal(){
        System.out.println("Animal - the abstract cclass's constructor");
    }
    public abstract void sound();

}

class Dog extends Animal{

    public void sound(){
        System.out.println("Bark!!");
    }

}
class Lion extends Animal{

    public void sound(){
        System.out.println("Rawr!!");
    }

}

class AbstractClass{

    public static void main(String[] args) {
        //always object(right) side method is called. the left side is reference
        //the default constructor of the refernce will be called 
        Animal r = new Dog(); //look the refence of abstract class is used
        r.sound();

         //the default constructor of the refernce will be called bcoz in inheritance the default constructor gets autometically called
        Dog r2 = new Dog();
        r2.sound();
    }

}