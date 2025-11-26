package Pillars;
class Shape {
    void draw(){
        System.out.println("sahpe");
    }   
}

class Circle extends Shape {
    @Override
    void draw(){
        super.draw();//this calls the super class method
        System.out.println("circle");
    }
    
}

public class Overriding {

    public static void main(String[] args) {
        Circle r = new Circle();
        // r.draw();

        //the left side is called reference and right side is called object
        //the circle inherits shape hence we can use the reference of shape while creating circle object
        Shape r1 = new Circle();
        r1.draw(); //the oject side is called

        Shape r2 = new Shape();
        // r2.draw();

        // the shape object can't be created from citrcle because circle inherits shape not the other way round 
        // Circle r3 = new Shape();
    }
    
}
