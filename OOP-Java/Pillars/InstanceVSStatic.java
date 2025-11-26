// package Pillars;
/*
instance block needs object to be executed and it gets executed before constructor. it is just represenyted by a curly brackets 
whereas
Static block doesn;t need any object it is a class method and doen't need object to be invoked 
also you can just access static variable and ,methods in the static block not other variable and methods
 */
class InstanceVSStatic{

    InstanceVSStatic(){
        System.out.println("just a test that instance block will be executed first");
    }

    //Instance block- executed at the time of object creation
    {
        System.out.println("Instance block!!");
    }

    //static block- executed at the time of loaded .class file in jvm 
    static{
        System.out.println("static block");
    }

    public static void main(String[] args){
        InstanceVSStatic a = new InstanceVSStatic();
    }
}


