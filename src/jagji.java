public class jagji {

    static void main(String[] args) {
        MyThread_1 thread_1 =new MyThread_1();
        MyThread_2  thread_2 = new MyThread_2();
        thread_1.start();
        thread_2.start();


    }

}


class MyThread_1 extends Thread{
    public void run(){
        int i =0;
        while(i < 3000){
        System.out.println("i am cooking the things");
        i++;
    }}
}
class MyThread_2 extends Thread{
    public void run(){
        int i =0 ;
        while(i<3000){
        System.out.println("i am chatting with the her the things");
        i++;
    }
}}