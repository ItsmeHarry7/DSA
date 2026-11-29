package Arrays.Task1;

public class AvgOfArray {
    public static void main(String[] args) {
        int[] arr = new int[10];
        
        for ( int i= 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 10);
        }
        int sum = 0;
        for(int ele : arr){
            sum+=ele;
        }
        int avg = sum / arr.length;
        System.out.println(sum);
        System.out.println(avg);
    }
}
