public class removesame {
    // Remove Duplicate from the String
    // abbccda

    public static boolean[] map = new boolean[26];

    public static void removeduplicate(String str, int idx, String newString) {

        if (idx == str.length()) {
            System.out.println(newString);
            return;
        }
        char CurChar = str.charAt(idx);
        if (map[CurChar - 'a']) {
            removeduplicate(str, idx + 1, newString);
        } else {
            newString += CurChar;
            map[CurChar - 'a'] = true;
            removeduplicate(str, idx + 1, newString);
        }
    }

    public static void main(String[] args) {
        String str = "abbccda";
        removeduplicate(str, 0, " ");
    }
}
