import java.util.Scanner;


public class Loops {
    public static void main(String[] args) {

        // FOR LOOP
        // for(int i=0;i<11;i++)
        // {
        //     System.out.println(" "+i);
        // }

        //WHILE LOOP
        // int i=0;

        // while(i<11)
        // {
        //     System.out.println(i);
        //     i++;
        // }

        //DO WHILE

    //     int i=0;
        
    //     do{
    //         System.out.println(i);
    //         i++;
    //     }while(i<11);
        
        Scanner sc = new Scanner(System.in);
        int i,sum=0;

         System.out.println("Enter the Number ");
         int num = sc.nextInt();
        
         for(i=1;i<=num;i++)
         {
            
            sum=i + sum;
            sc.close();
         }
         
         System.out.println("Sum of all number is " + sum);
         
        }
        
}
