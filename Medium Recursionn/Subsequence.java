public class Subsequence {

    public static void subSequence(String str, int idx,String newString){
        if(idx == str.length()){
            System.out.println(newString);
            return ;
        }

        //to be
        char curChar=str.charAt(idx);
        subSequence(str, idx+1, newString+curChar);

        //to not be 
        subSequence(str, idx+1, newString);

    }
    public static void main(String[] args) {
        
        String str="abc";
        
        subSequence (str,0,"");
    }
    
}
