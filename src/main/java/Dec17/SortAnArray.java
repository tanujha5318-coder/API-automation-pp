package Dec17;

import java.util.Arrays;

public class SortAnArray {
    public static void main(String[] args) {
     int arr[] = {8,6,5,9,2};
        System.out.println("before sorting : " + Arrays.toString(arr));

        for (int i = 0; i < arr.length-1 ; i++) {
            for (int j = 0; j < arr.length-1; j++) {
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("Arrays after sorting : " +Arrays.toString(arr));
    }
}
