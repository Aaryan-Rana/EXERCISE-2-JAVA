//STORE ATLEAST 5 INTEGERS IN AN ARRAY AND CALCULATE SUM AND AVERAGE.

public class Exercise8 {
    public static void main(String[] args) {
        int[]arr = {10,20,30,40,50};
        int sum = arr[0]+arr[1]+arr[2]+arr[3]+arr[4];
        System.out.println(sum);
        double avg = sum/arr.length;
        System.out.println(avg);
    }
    
}
