package Pillars;

// Var-args Method -> var args is known as variable argument.
                    // by using this concept we can pass any no. of parameters including zero parameter to the calling function


public class Var_Args_Method {

    public static void add(int ... a){
        int sum =0;
        //the values passed to this function will be considered in the array form
        for(int val : a){
            sum+=val;
        }
        System.out.println("sum is: "+sum);
    }

    public static void main(String[] args) {

        add(10); //10
        add(10, 20, 30); //60
        add(); //0
        
    }
    
}
