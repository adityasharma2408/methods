package you.methods;

import java.util.Arrays;

public class changeValue {
    static void main(String[] args) {
        int [] arr={24,8,5,9,8};
        change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change(int[] nums){
        nums[0] = 9;
    }
}
