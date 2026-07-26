import java.util.*;


public class Search1DA {
  
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int index=0;
        System.out.println("Enter the size of an Array");
        int size =  sc.nextInt();
        
        int a[] = new int[size];

        for(int i=0;i<size;i++)
        {
             a[i] = sc.nextInt();
        }

        System.out.println("Enter the number to be search ");
        int b = sc.nextInt();

        

        for(int i=0;i<size;i++)
        {
            if(a[i]==b)
            {
                 index = i;
            }
            
        }
        if(index ==0)
        {
            System.out.println("invalid Number ");
        }
        else
        {
            System.out.println("Index number of the Search Number  is " +index);
        }
        sc.close();
    }
}
