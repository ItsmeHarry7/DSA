package Arrays.Task1;

import java.util.Arrays;

public class SecondLargestEleUnsorted {
    public static void main(String[] args) {
        int [] arr = new int[10];
        for(int i  = 0;i< arr.length;i++){
            arr[i] = (int)(Math.random()*100);

        }
        System.out.println(Arrays.toString(arr));
        int largest1 = Integer.MIN_VALUE, largest2 = largest1;

        for(int i = 0;i<arr.length;i++){
            if(arr[i] > largest1){
                largest2 = largest1;
                largest1 = arr[i];
            }else if(arr[i] > largest2 && largest2 != arr[i]){
                largest2 = arr[i];
            }
        }
        System.out.println(largest1);
        System.out.println(largest2);
    }
}
