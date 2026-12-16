package Dec16;

public class LargestElementArray {
    public static void main(String[] args) {


        double[] input = {100,-6,500,54,899,66};
        double largest = input[0]; //100

        for (double num : input){
            if (largest<num){
                System.out.println("current largest : "+num);
                largest=num;
                System.out.println("now largest : "+num);
            }
        }
        System.out.println("largest : " + largest);
    }
}
