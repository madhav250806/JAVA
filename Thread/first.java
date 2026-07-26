public class first extends Thread {

    public void run()
    {
        System.out.println("Number 1 to 10 ");

        for(int i=0;i<=10;i++)
        {
            System.err.println("Thread "+i);
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
    public static void main(String[] args) {
        
        first obj = new first();

        obj.start();

        System.out.println("The code is executed after the run function ");

        for(int i=0;i<5;i++)
        {
            System.out.println("Main "+i);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){}

        }
    } 
}
