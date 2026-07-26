public class Findocccur {
    public static int first = -1;
    public static int last = -1;

    public static void findOccurrance(String str, int idx, char element) {
        if (idx == str.length()) {
            System.out.println("First occurrence: " + first);
            System.out.println("Last occurrence: " + last);
            return;
        }

        char curChar = str.charAt(idx);// curchar current characteR
        if (element == curChar) {
            if (first == -1) {
                first = idx;
            } else {
                last = idx;
            }
        }

        findOccurrance(str, idx + 1, element); // <--- Always call next step
    }

    public static void main(String[] args) {
        String str = "abccdoifaaaah";
        findOccurrance(str, 0, 'a');
    }
}
