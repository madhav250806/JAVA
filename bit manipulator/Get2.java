public class Get2 {
    
    public static void main(String[] args) {
        
        int n=9;
        int pos =3;
        int bitmask =  3<<pos;
        /**
         * 9=1001
         * 2<<3
         * 0010<<3
         * 10000
         *  1001
         * =00000
         */
        if( (bitmask & n) == 0)
            System.out.println("0");
        else
            System.out.println("1");
        
    }
}
