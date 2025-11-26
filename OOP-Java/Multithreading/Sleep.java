// package Multithreading;

class Sleep extends Thread{

    @Override
    public void run(){

        try{
            String name = Thread.currentThread().getName();
            for(int i=0; i<3; i++){
            System.out.println(name);
            // Thread.sleep(3000); -> this throws interuptted exception so you can't just write it in the method you need to handle it and you can't use throws directly in the overriden method so use try catch block to handle this.
            Thread.sleep(3000);
            }
            
        }catch(InterruptedException e){

        }
        

    }
    
}

class A{
    public static void main(String[] args) {
        Sleep t1 = new Sleep();
        Sleep t2= new Sleep();
        Sleep t3= new Sleep();

        t1.start();
        t2.start();
        t3.start();

        t1.setName("Thread1");
        t2.setName("Thread2");
        t3.setName("Thread3");
    }
}


/*
remove the package name from the top:

(base) PS C:\Users\hp\Desktop\OOP\oop-java\multithreading> javac Sleep.java
(base) PS C:\Users\hp\Desktop\OOP\oop-java\multithreading> java A
Thread1
Thread3
Thread2
Thread1
Thread3
Thread2
Thread1
Thread2
Thread3
 */