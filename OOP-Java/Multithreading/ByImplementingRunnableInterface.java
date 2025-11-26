package Multithreading;

public class ByImplementingRunnableInterface implements Runnable {

    // #runnable interface has only single abstract method name run()
    @Override
    public void run(){

        //thread job (code)
        for(int i=0; i<5; i++){
            System.out.println("chile thread ");
        }

    }
    
}

class A{
    public static void main(String[] args) {
        ByImplementingRunnableInterface r = new ByImplementingRunnableInterface();
        //you can'y write th.start() here . because the start method is in the thread class not in the runnable interface

        // so to exexute the runnable interface run method you need to make a thread with the refernce to the interface
        Thread t = new Thread(r);

        t.start();

        // main thread function
        for(int i=0; i<5; i++){
            System.out.println("Main thread");
        }
    }
}


// output:- both threads are running independently and simultaeously
//Nikita
// Kumari
// Nikita
// Nikita
// Kumari
// Nikita
// Kumari
// Nikita
// Kumari