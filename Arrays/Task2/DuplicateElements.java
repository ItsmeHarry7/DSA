package Arrays.Task2;

import java.util.Arrays;

public class DuplicateElements {
    
    public static void main(String[] args) {
             int arr[] = { 1, 3, 2, 2,5, 6, 7, 3, 2, 4, 5, 7, 6, 2, 3, 9, 2 };
        System.out.println(Arrays.toString(arr));
        duplicateElements(arr);
    }

    private static void duplicateElements(int[] arr) {
        boolean [] trace = new boolean[arr.length];
        for(int i = 0 ; i < arr.length;i++){
            if(trace[i] ) continue;
            int count = 1;
            for(int j = i+1;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    count++;
                    trace[j] = true;
                }
            }

            if(count > 1) System.out.println(arr[i]);
        }
    }

    

}
