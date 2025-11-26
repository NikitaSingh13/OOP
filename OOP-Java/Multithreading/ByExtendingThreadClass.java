
// LEC- 70

package Multithreading;

// everything inside this class / the block present here is called define a thread
class ByExtendingThreadClass extends Thread{

    // run() function is already present in the thread class
    @Override
    public void run(){
        // all work/code inside here is called thread job.
        try{
            // we wnat to print our name 5 times by using the thread
            for(int i=0; i<5; i++){
                System.out.println("Nikita");
                Thread.sleep(1000);
            }
        }catch(InterruptedException e){

        }

    }
    
}

class A{
    public static void main(String[] args) throws InterruptedException {

        // here we have 2 thread one the main() thread and other the child 'th.start()' thread. 
        // it becomes two only when th.start() is called till the object creation only one thread of main() is considered.
        ByExtendingThreadClass th = new ByExtendingThreadClass();
        th.start(); // this method invokes the thread and make it run (the start method calls run internally)

        //we want our main thread to print my last name 5 time like the child thread prints our first name 5 times.
        for(int i=0; i<5; i++){
            System.out.println("Kumari");
            Thread.sleep(1000);
        }
    }
}


//output: each pair is printed after 1sec(1000ms) of aleep interval so in total 5 sec.
        // this happend because we used thread otherwise this would have taken us 10 sec because only single main() thread would have been there.
// Kumari
// Nikita
// Kumari
// Nikita
// Kumari
// Nikita
// Kumari
// Nikita
// Kumari
// Nikita