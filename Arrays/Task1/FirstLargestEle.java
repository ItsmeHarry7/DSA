package Arrays.Task1;

import java.util.Arrays;

public class FirstLargestEle {
    public static void main(String[] args) {
        int [] arr = new int[10];
        for(int i = 0; i< arr.length;i++){

            arr[i] = (int)(Math.random()*100);
        }
        System.out.println(Arrays.toString(arr));
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length;i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        System.out.println(largest);
    }
}
