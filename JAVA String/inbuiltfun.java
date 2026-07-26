//import java.util.*;

public class inbuiltfun {

    public static void main(String[] args) {
        
        //Function of String 

        //Concatenation  = Joining of 2 String 

        String Firstname =  "Tony";
        String Lastname  = "Stark";
        
        String fullname = Firstname + " " + Lastname;

        System.out.println(fullname);
        // measuring lenght
            // variable.length()
        System.out.println(fullname.length());    
        
        //charAt
        //var.charAt(position)
        //Print single character from the String 
        for(int i=0;i<fullname.length();i++)
        {
            System.out.println(fullname.charAt(i));
        }
    }
}
