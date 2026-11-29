//SEARCH FOR TARGET VALUE IN ARRAY USING LOOP.PRINT WHETHER IT WAS FOUND AND ITS INDEX IF FOUND 

public class Exercise10 {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };
        int target = 30;
        boolean found = false;
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                found = true;
                index = i;
                break;
            }
        }

        if (found) {
            System.out.println("Target value " + target + " found at index: " + index);
        } else {
            System.out.println("Target value " + target + " not found in the array.");
        }
    }
}
