package Searching;

import java.util.Arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int [] arr = new int[20];
        for(int i = 1; i< arr.length;i++){
        arr[i-1] = (int)(Math.random()*100);
        }
        System.out.println(Arrays.toString(arr));
        int search = 90;
        // int pos = linerIterative(arr,search);
        int pos = linearRecursive(arr,search,0,arr.length-1 );
        if(pos != -1){
        System.out.println(pos);

        }else{
        System.out.println("not present");
        }
        }

        public static int linerIterative(int [] arr, int serach){
        for(int i = 0 ;i<arr.length;i++){
        if(arr[i] == serach) return i;
        }
        return -1;
        }

        public static int linearRecursive(int [] arr, int search, int start, int
        end){
        if(start > end) return -1;
        if(arr[start] == search) return start;
        return linearRecursive(arr, search, ++start, end);
        
    }
}
