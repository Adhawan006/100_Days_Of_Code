package hundred_days_of_code.Day94;
import java.util.Arrays;
import java.util.HashMap;

public class sum2 {
    public static void main(String[] args) {
        int[] arr = {12, 21, 5, 19, 14, 21};
        System.out.println(Arrays.toString(findEl(arr, 17)));

    }
    public static int[] findEl(int[] arr, int target){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int x = 0; x < arr.length; x++){
            int complement = target - arr[x];

            if(map.containsKey(complement)){
                return new int[]{map.get(complement), x};
            }
            map.put(arr[x], x);
        }
        return new int[] {-1, -1};
    }   
}
