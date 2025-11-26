package Pillars;
/*
 1. this keyword refers to the current object or constructor
 2. whenever the name of instance and local variable both are
  same then our runtime env jvm gets confused that which one
   is local and which one instance variable, to avoid this problem we use this keyword.

 */


public class ThisKeyword {

    int  a;
    ThisKeyword(){

        this(200);//this refers to the paramerized constructor below

    }
    ThisKeyword(int a){
        this(); //this refers to the default constructor
        this.a=a; //this refers to the istance

    }

    void show(){
        System.out.println(this); //this refers to the object
    }

    public static void main(String[] args) {
        ThisKeyword r = new ThisKeyword(100);
        System.out.println(r);
        r.show();
    }
    
}
