public class substring {
    public static void main(String[] args) {
        
        //s1.substring(starting index , ending index)
        //it will see s1 and select the context in between starting and ending of Index what we have //given 

        //if we not pass ending index it will automatically choose the ending index

        //Strings  are immutable 

        String s1 = "My name is Tony";
        String s2= s1.substring(11,s1.length());

        System.out.println(s2);
    }
}
