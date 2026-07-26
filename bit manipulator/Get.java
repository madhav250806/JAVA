public class Get{
    public static void main(String[] args) {
        int n=5;
        int pos=2;
        int bitMask = 1<<pos; 
        //Steps to solve the following 
        /*
            1<<2
            0001(Binary)<<2 (now lefting left)
            0100 
            now comparing this to n operstor & so 
            0100 & binary of 5 
            0100 & 0101
            we get
            0100 != 0 
            so bit was one  
                    */

        if((bitMask & n) == 0)
        {
            System.out.println("Bit was Zero");

        }
        else
        {
            System.out.println("bit was One ");
        }

    }
}