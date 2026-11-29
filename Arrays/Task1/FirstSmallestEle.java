package Arrays.Task1;
import  java.util.*;
public class FirstSmallestEle {
    public static void main(String[] args) {
        int [] arr = new int[10];
        for(int i = 0; i<arr.length;i++){
            arr[i] = (int)(Math.random()*100);

        }
        System.out.println(Arrays.toString(arr));
        int smallest = Integer.MAX_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }
}
