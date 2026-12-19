package Dec16;

public class CountVowelsConst {
    public static void main(String[] args) {
        String str = "neosoft";
        int vCount =0;
        int constCount=0;
        for (int i =0;i<str.length();i++){
            char ch = str.charAt(i);
            if (ch=='a'|| ch=='e'||ch=='i'|| ch=='o' || ch=='u'){
              vCount++;
            }else {
                constCount++;
            }
        }
        System.out.println("vowels : "+vCount);
        System.out.println("Consonants : "+constCount);
    }
}
