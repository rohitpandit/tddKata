package tdd;

public class Calculator {
    public int add(String numbers){
        if(numbers.length()==1){
            return Integer.parseInt(numbers);
        }
        String[] nums = numbers.split(",");
        int res = 0;
        if(nums.length == 2){
            res = Integer.parseInt(nums[0]) + Integer.parseInt(nums[1]);
        }

        return res;
    }
}
