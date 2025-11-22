public class jageet_3 {





    static class jashanthread  extends  Thread{

         jashanthread(String name){

             super(name);
             System.out.println("the thread name is the " + name);

         }


        @Override
        public void run(){

        }


    }


    static void main() {

        jashanthread js = new jashanthread("jagjeet");
        jashanthread js_2 = new jashanthread("jagjeetsingh");

        js.start();
        js_2.start();
        System.out.println("the thread id of the "+ js.getName()+ "is "+ js.getId() );
        System.out.println("the thread id of the "+ js_2.getName()+ "is "+ js_2.getId() );


    }



}
