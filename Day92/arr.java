// package hundred_days_of_code.Day92;
// import java.util.Arrays;
// public class arr{
//     public static void main(String[] args) {
//         int[] arr = {10, 15, 9, 21, 25, 33, 43, 53, 14, 63};
//         System.out.println(Arrays.toString(del_Arr(arr, 25, 4)));
//     }
// public static int[] del_Arr(int[] arr, int num, int index){
//     int[] newArr = new int[arr.length - 1];

//     for(int x = 0; x <= index - 1; x++){
//         newArr[x] = arr[x];
//     }
//    //10 15 9 21
//     for(int x = index; x < arr.length - 1; x++){
//         newArr[x] = arr[x + 1];
//     }
//     return newArr;

// }
// }

package hundred_days_of_code.Day92;
import java.util.Arrays;
public class arr{
    public static void main(String[] args) {
        int[] arr = {10, 15, 9, 21, 33, 0, 0, 0};
        System.out.println(Arrays.toString(del_Arr(arr, 21, 3)));
    }
public static int[] del_Arr(int[] arr, int num, int index){
    int n = 5;

    for(int x = index; x < n - 1; x++){
        arr[x] = arr[x + 1];
    }
    arr[n - 1] = 0;
    n--;

    return arr;
}
}

