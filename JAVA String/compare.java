public class compare {
    public static void main(String[] args) {

        // Comparing String using inbuilt strings function

        // s1.compareTo(s2)
        // string1 first letter is compare/substracted from first letter of 2nd String
        // 1 s1 > s2 : +ve value
        // 2 s1 == s2 : 0
        // 3 s1 < s2 : -ve value
        String name1 = "Tony";
        String name2 = "Tony";

        if (name1.compareTo(name2) == 0) {
            System.out.println("Same string");
        } else {
            System.out.println("not same");
        }

    }
}
