package hundred_days_of_code.Day95;
import java.util.Arrays;

public class sum3 {
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        System.out.println(Arrays.toString(findIndex(arr, 2)));
    }
    public static int[] findIndex(int[] arr, int target){

        Arrays.sort(arr);
        //-4 -1 -1 0 1 2
        for(int x = 0; x < arr.length - 2; x++){
            int fixedEl = arr[x];

           
            int left = x + 1;
            int right = arr.length - 1;

             while(left < right){

            int sum = fixedEl + arr[left] + arr[right];
            if(sum == target){
                return new int[] {x, left, right};
            }
            else if(sum < target){
                left++;
            }
            else{
                right--;
            }
        }
        }
         return new int[]{-1, -1, -1};
    }
}
