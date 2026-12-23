// package hundred_days_of_code.Day91;
// import java.util.Arrays;
// public class arr{
//     public static void main(String[] args) {
//         int[] arr = {10, 15, 9, 21, 33};
//         System.out.println(Arrays.toString(insert_Arr(arr, 25, 3)));
//     }
// public static int[] insert_Arr(int[] arr, int num, int index){
//     int[] newArr = new int[arr.length + 1];

//     for(int x = 0; x <= index - 1; x++){
//         newArr[x] = arr[x];
//     }
//     //10, 15, 9
//     newArr[index] = num;
//     //10 15 9 25
//     for(int x = index; x < arr.length; x++){
//         newArr[x+1] = arr[x];
//     }
//     return newArr;

// }
// }

package hundred_days_of_code.Day91;
import java.util.Arrays;
public class arr{
    public static void main(String[] args) {
        int[] arr = {10, 15, 9, 21, 33, 0, 0, 0};
        System.out.println(Arrays.toString(insert_Arr(arr, 25, 3)));
    }
public static int[] insert_Arr(int[] arr, int num, int index){
    int n = 5;

    for(int x = n; x > index; x--){
        arr[x] = arr[x - 1];
    }
    arr[index] = num;

    return arr;
}
}