public class movetoend {

    public static void moveAllX(String str,int idx,int count , String newString){

        if(idx==str.length()){
            for(int i=0;i<count;i++){
                newString+= 'x';
            }
            System.out.println(newString);
            return ;
        }

        char CurChar = str.charAt(idx);
        if(CurChar=='x'){
            count ++;
            moveAllX(str, idx+1, count, newString);
        }
        else{
            newString += CurChar;
            moveAllX(str, idx+1, count, newString);
        }
    }
    public static void main(String[] args) {

        String str = "axbcxxxxd";

        moveAllX(str, 0, 0, " ");
        
    }
}
