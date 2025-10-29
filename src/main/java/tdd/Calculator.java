package tdd;

public class Calculator {
    public int add(String numbers){
        int res = 0;
        if(numbers.isEmpty()){
            return res;
        }
        String[] nums = numbers.split("[,\n]+");
        for(String num: nums){
            res += Integer.parseInt(num);
        }

        return res;
    }
}
