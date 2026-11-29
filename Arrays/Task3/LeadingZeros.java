package Arrays.Task3;

import java.util.Arrays;

public class LeadingZeros {
    public static void main(String[] args) {
        int[] arr = { 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 0, 1, 1 };
        System.out.println(Arrays.toString(arr));
        int i = 0, j = i;
        while (i < arr.length) {
            if (arr[i] == 1) {
                arr[i] = 0;
                j++;
            }
            i++;
        }

        System.out.println(j);
        for(int p = arr.length-j; p < arr.length;p++){
            arr[p] = 1;
        }
        System.out.println(Arrays.toString(arr));
    }
}
