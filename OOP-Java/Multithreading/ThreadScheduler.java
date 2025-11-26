
// Thread Scheduler - > it is the part of JVM ehich executes multiple threads on a single processor randomly
/*
 * WAYS OF THREAD SCHEDULING(OR JUST SCHEDULING)->
 *                                          I) FCFS
 *                                           II) SJF
 *                                          III) round robin
 */


 //TO RUN THE CODE : -
//  PS C:\Users\hp\Desktop\OOP\oop-java\multithreading>
//   javac ThreadScheduler.java
//   java Main

class ThreadScheduler extends Thread {

    @Override
    public void run(){

        String name = Thread.currentThread().getName();
        for(int i=0; i<5; i++){
            System.out.println(name);
        }

    }
    
}

class Main{
    public static void main(String[] args) {

        ThreadScheduler t1 = new ThreadScheduler();
        ThreadScheduler t2 = new ThreadScheduler();
        ThreadScheduler t3 = new ThreadScheduler();


        //thread names- by using hese thread names we can call current thread in tha child class
        t1.setName("thread1");
        t2.setName("thread2");
        t3.setName("thread3");
        
        // child threads
        t1.start();
        t2.start();
        t3.start();

        // main thread
        String name = Thread.currentThread().getName();
        for(int i=0; i<5; i++){
            System.out.println(name);
        }


    }
}
