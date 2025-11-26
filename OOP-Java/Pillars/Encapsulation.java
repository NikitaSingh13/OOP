package Pillars;
class A{
    private int value;
    void setValue(int value){
        this.value = value;
    }

    int getValue(){
        return value;      
    }
}

public class Encapsulation {

    public static void main(String[] args) {
        A r = new A();
        // r.value = 100;
        r.setValue(100);
        int c = r.getValue();
        System.out.println(c);
    }
       
}
