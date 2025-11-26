package Pillars;
//Super & this keyword

/*
1. super keywod ->refers to the object of super class. used when we want to call the object,
 constructor or methof of super class through sub class object.
 only used when the variable or method name in the super class and sub class is same.
 to avoid the confusion btw super and sub classes's same name variable and method we use super class
 we don't need to write in case of deafult constructor but we do need to write in case of parameterized constructor
 
2. this keyword -> 
 
 */


    class A{
        int a;
        int c = 20;
        A(int a){
            this.a=a;
        }
        void show(){
            System.out.println(c);
        }
    }
    class B extends A{
        String b;
        int c = 10;
        B(int a, String b){
            super(a);
            this.b=b;
        }
        
    }

public class SuperKeywords {

    public static void main(String[] args) {
        B obj = new B(60, null);
        System.out.println();
        System.out.println(obj.a);

        A obj2 = new A(0);
        obj2.show();
    }

    
}
