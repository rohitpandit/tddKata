package tdd;

public class Calculator {
    public int add(String numbers){
        if(numbers.length()==1){
            return Integer.parseInt(numbers);
        }
        return 0;
    }
}
