package Dec16;

public class ReverseString {
    public static void main(String[] args) {
       String str = "Tanuja";
       String rev = "";
       for (int i = str.length()-1;i>0;i--){
           rev = rev+str.charAt(i);
       }
        System.out.print(rev);
    }
}
