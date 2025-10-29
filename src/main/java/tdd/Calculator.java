package tdd;

public class Calculator {
    public int add(String inputNumbers){
        int res = 0;
        String numbers = inputNumbers;
        if(numbers.isEmpty()){
            return res;
        }
        String delimiter = "[,\n]+";
        if(numbers.startsWith("//")){
            delimiter = String.valueOf(numbers.charAt(2));
            numbers = numbers.replaceFirst("//"+delimiter+"\n","");
        }
        String[] nums = numbers.split(delimiter);
        for(String num: nums){
            res += Integer.parseInt(num);
        }

        return res;
    }
}
