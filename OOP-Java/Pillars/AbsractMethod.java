package Pillars;
/*
 *NOTES:
 Abstract Method- a method which contains abstract modifier at the time of declaration is called abstract method
 1) it can only be used in abstract class
 2) it doesn't contain any body ( no {}  )
 3) abstract methods must be overriden in sub classes otherwise it will also be a abstract class
 4) whenever the action is common but the implementation is different we should use abstract method
 */


abstract class Developer{
    public abstract void develop();
}
class Html extends Developer{
    @Override
    public void develop(){

        System.out.println("Html is developed");

    }
}
class Java extends Developer{
    @Override
    public void develop(){

        System.out.println("Java is developed");

    }
}
public class AbsractMethod {
    public static void main(String[] args) {
        Html r = new Html();
        r.develop();
    }
    
}
