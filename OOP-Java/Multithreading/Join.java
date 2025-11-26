// package Multithreading;

class Join extends Thread{

    @Override
    public void run(){
        try{
            String name = Thread.currentThread().getName();
            for(int i=0; i<3; i++){
                System.out.println(name);
                Thread.sleep(3000);
            }
        }
        catch(InterruptedException e){

        }
    }
}
    

class A{
    public static void main(String[] args) {
        Join t1 = new Join();
        Join t2 = new Join();
        Join t3 = new Join();

        t1.setName("Thread1");
        t2.setName("Thread2");
        t3.setName("Thread3");

        //we wan't to run the t2 thread first and completely so;-
        t2.start();
        try{
            t2.join();

        }
        catch(InterruptedException e)
        {

        }
        t1.start();
        t3.start();
    }
}


/*
 (base) PS C:\Users\hp\Desktop\OOP\oop-java\multithreading> javac Join.java
(base) PS C:\Users\hp\Desktop\OOP\oop-java\multithreading> java A 
Thread2
Thread2
Thread2
Thread1
Thread3
Thread1
Thread3
Thread3
Thread1
 */