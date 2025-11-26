package Pillars;

// Interface - it is just like a class which contains only abstract method
                // to achive interface java provudes a keyword called implements

// interface methods are by deafault public and abstract and interface variables are by default public, static and final.
// interface methids must be overriden inside the implementing classes
// interface is nothing but deals with client and developer

import java.util.Scanner;

interface client {

    //always inilize the variable bcoz it is final
    int id = 101; //public+staic+final

    void input(); //public + abstract
    void output(); //public + abstract
    
}

class Nikita implements client{

    String name;
    int salary;

    @Override 
    public void input(){
        Scanner sc = new Scanner(System.in);
        name = sc.nextLine();  
        salary=sc.nextInt(); 
        sc.close();    
    }

    @Override
    public void output(){
        System.out.println(id + name+ " "+ salary);
    }
}

public class Interface {

    public static void main(String[] args) {

        // Nikita r = new Nikita(); 
        //or we can use the refernce of the interface as well
        client r = new Nikita();
        // r.input();
        // r.output();

        //the variable can directly be called because it is static and static can directly be called with the clas name
        System.out.println(client.id);
        
    }
    
}
