public class Set {
    public static void main(String[] args) {
        int n=5;
        int pos = 1;
        int bitmask = 1<<pos;
        //How it is solving 
        /*
         * 1) 1<<pos
         *      0001<<1
         *      0010 
         *  2)  comparing BM with n using or bitwise operator
         *      0010 | binary of 5
         *      0010 | 0101
         *      0111
         *      7
         */

        int newNumber = bitmask | n ;

        System.out.println(newNumber);

    }
}
