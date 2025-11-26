package Pillars;
//HIRARCHIAL INHERITANCE


    class A{
        int a;
        A(int a){
            this.a=a;
        }
    }
    class B extends A{
        String b;
        B(int a, String b){
            super(a);
            this.b=b;
        }
    }


public class HierarchialInheritance {
    public static void main(String[] args) {
        B obj = new B(2, "hello");
        System.out.println('\n'+obj.b);
    }
    
}
