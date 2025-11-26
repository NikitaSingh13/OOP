
// to run  this file use terminal commands first go to the folder path where it is situated - /packages
// then write command- javac -d . example1.java | this will create a folder named Nikita where example1.class file will exist
// then run- java Nikita.example1

package Nikita; 

//we made this class public because we wanna use this in outer classes as well
public class example1 {
    //we can change the access modifers here and see the accessibilty in outer classes or same classes
    protected void show(){
        System.out.println("hello!!!!");

    }
}
// class Main extends example1{
//     public static void main(String[] args) {
//         Main r = new Main();
//         r.show(); // the show was made protected so here it won't be accessed
//     }
// } 

