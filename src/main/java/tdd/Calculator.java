package tdd;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Calculator {
    public int add(String inputNumbers) {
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
        List<Integer> negatives = new ArrayList<>();
        for(String num: nums){
            int parsedNum = Integer.parseInt(num);
            if(parsedNum > 0){
                res += parsedNum;
            }else{
                negatives.add(parsedNum);
            }
        }

        if(!negatives.isEmpty()){
            String message = "negative numbers not allowed " +
                    negatives.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining(", "));
            throw new IllegalArgumentException(message);
        }

        return res;
    }
}
