package Dec16;

public class Palindrome {
    public static void main(String[] args) {
        String str = "mom";
        String rev ="";
        for (int i = str.length()-1;i>=0;i--){
            rev = rev +str.charAt(i);
        }
       // System.out.print(rev);
        if (rev.equals(str)){
            System.out.println("palindrome");
        }else {
            System.out.println("not a palindrome");
        }
    }
}
