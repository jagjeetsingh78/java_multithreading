import java.sql.SQLOutput;

public class jaggi {


   static  class ThirdThread implements Runnable {
        @Override
        public void run() {
            int i =0;
            while(i<3000){
            IO.println("i am the third thread");

        }}

    }
    static class FourthThread implements Runnable {
        @Override
        public void run() {
            int i =0;
            while(i<3000){
                IO.println("i am the 4  thread");

            }}

    }


    static void main() {


        ThirdThread bul1 =new ThirdThread();
        FourthThread bul2= new FourthThread();
        Thread gun1 =new Thread(bul1);

        Thread gun2 =new Thread(bul2);
        gun2.start();
        gun1.start();



    }
}
