public class Set2 {

    public static void main(String[] args) {
        
        int n=7;
        int pos =3;

        int bitmask=2<<pos;

        int newnumber = bitmask | n;

        System.out.println(newnumber);
    }
    
}
