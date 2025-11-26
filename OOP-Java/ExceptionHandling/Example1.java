package ExceptionHandling;

public class Example1 {

    public static void main(String[] args) {
        System.out.println("main started");

        int a = 10, b =0;
        try{
            int c = a/b;
            System.out.println(c);
        }
        catch(Exception e){
            System.out.println(e); // main started java.lang.ArithmeticException: / by zero
        }

        System.out.println("main ended");
    }
    
}
