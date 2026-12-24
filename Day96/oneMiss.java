package hundred_days_of_code.Day96;

public class oneMiss {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        System.out.println(search(arr, 6));
    }
    public static int search(int[] arr, int n){
        //1 2 3 4 5 6
        int xor_1 = 0;
        int xor_2 = 0;
        for(int x = 1; x <= n; x++){
             xor_1 = xor_1 ^ x;
        }
        for(int x = 0; x < arr.length; x++){
            xor_2 = xor_2 ^ arr[x];
        }
        return xor_1 ^ xor_2;
    }
    
}
