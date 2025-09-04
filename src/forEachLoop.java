public class forEachLoop {
    public static void main(String[] args) {
        int nums[] = new int[4];
        nums[0] = 4;
        nums[1] = 3;
        nums[2] = 5;
        nums[3] = 7;
//
//        for (int i = 0; i < nums.length; i++) {
//            System.out.println(nums[i]);
//        }

        for(int n : nums) {
            System.out.println(n);
        }
    }
}