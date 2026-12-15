package Array_con;
// time complexity of(n) 
// technique used: Transform and conquer
import java.util.Stack;
public class ReversePolishNotationList {

    public int evalRPN(String[] tokens) {
        int num1;
        int num2;
        Stack <Integer> stc = new Stack();
        for ( int i = 0; i < tokens.length ; i++){
            switch (tokens[i]) {
    case "+":
        stc.push(operation(stc.pop(), stc.pop(), "+"));
        break;

    case "-":
        stc.push(operation(stc.pop(), stc.pop(), "-"));
        break;

    case "*":
        stc.push(operation(stc.pop(), stc.pop(), "*"));
        break;

    case "/":
        stc.push(operation(stc.pop(), stc.pop(), "/"));
        break;

    default:
        int num = Integer.parseInt(tokens[i]);
        stc.push(num);
}
        }

        return stc.pop();
        
    }

// function to perform the operation based on the operand
// to reduce the code repetition in the switch case
    public Integer operation(Integer num1, Integer num2, String operand){
            switch (operand) {
                case "+":
                return num2 + num1;

                case "-":
                return num2 - num1;

                case "*":
                return num2 * num1;

                case "/":
                return num2 / num1;

            }
            return 0;
    }
}

