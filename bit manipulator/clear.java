public class clear {
    public static void main(String[] args) {
        int n=5;
        int pos=2;
        int bitmask = 1<<pos;
        //How it is solving 
        /*AND with NOT
         * 1) 1<<pos
         *      0001<<2
         *      0100
         *  2) Not operator
         *      ~(0100)
         *      1011
         *  3) comparing 2 answer with binary of 5
         *      1011 & 0101
         *      0001
        */
        int notBitMask = ~(bitmask);

        int newNumber= notBitMask & n;

        System.out.println(newNumber);
    } 
}
