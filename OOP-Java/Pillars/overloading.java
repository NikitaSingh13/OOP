package Pillars;
public class overloading {

    void add(){
        System.out.println(10+5);
    }

    void add(int a, int b){
        System.out.println(a+b);
    }
    
    public static void main(String[] args) {
        overloading r = new overloading();
        r.add();
        r.add(30, 5);
    }
}
