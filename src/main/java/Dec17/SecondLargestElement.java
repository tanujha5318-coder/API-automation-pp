package Dec17;

public class SecondLargestElement {
    public static void main(String[] args) {
        int arr[] = {8,16,32,1,6};
        int max = arr[0];

        for (int i =0; i< arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }

        int secMax = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]!= max && arr[i]>secMax){
                secMax = arr[i];
            }
        }
        System.out.println("second largest number :" + secMax);
    }
}
