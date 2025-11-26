// package Multithreading;

class Suspend_And_Resume extends Thread{
    @Override
    public void run(){

        try{
            String name = Thread.currentThread().getName();
            for(int i=0; i<3; i++){
                System.out.println(name);
                Thread.sleep(2000);
            }

        }
        catch(InterruptedException e){

        }

    }    
}

class A{
    public static void main(String[] args) {
        Suspend_And_Resume t1 = new Suspend_And_Resume();
        Suspend_And_Resume t2 = new Suspend_And_Resume();
        Suspend_And_Resume t3 = new Suspend_And_Resume();

        t1.setName("Thread1");
        t2.setName("Thread2");
        t3.setName("Thread3");

        t1.start();
        t2.start();

        t2.suspend();

        t3.start();

        t2.resume();
    }
}
