import java.util.Stack;
import java.util.HashMap;
public class Infix {
    public static String translate(String s){
        Stack<String> letters = new Stack<>();
        String result = "";
        String placeHolder = "";
        String topStr = "";
        for(int i = 0; i < s.length(); i++){
            placeHolder = s.substring(i,i+1);
            if(placeHolder.matches("\\d+")||placeHolder.matches("[a-zA-Z]+")){
                result += placeHolder;
            }
            else if(placeHolder.contains("(")){
                letters.push(placeHolder);
            }
            else if(placeHolder.contains(")")){
                while(!letters.isEmpty() && !letters.peek().equals("(")){
                    result += letters.pop();
                }
                if(!letters.isEmpty()){
                    letters.pop();
                }
            }
            else{
                while(!letters.isEmpty() && !letters.peek().equals("(")){
                    topStr = letters.peek();
                    int topVal = 0;
                    int curVal = 0;
                    if(placeHolder.contains("^")){
                        curVal += 3;
                    }
                    if(placeHolder.contains("*")||placeHolder.contains("/")){
                        curVal += 2;
                    }
                    if(placeHolder.contains("+")||placeHolder.contains("-")){
                        curVal = 1;
                    }
                    if(!placeHolder.contains("^")&&!placeHolder.contains("*")&&!placeHolder.contains("/")&&!placeHolder.contains("+")&&!placeHolder.contains("-")){
                        curVal = -1;
                    }
                    if(topStr.contains("^")){
                        topVal = 3;
                    }
                    if(topStr.contains("*")||topStr.contains("/")){
                        topVal += 2;
                    }
                    if(topStr.contains("+")||topStr.contains("-")){
                        topVal = 1;
                    }
                    if(!topStr.contains("^")&&!topStr.contains("*")&&!topStr.contains("/")&&!topStr.contains("+")&&!topStr.contains("-")){
                        topVal = -1;
                    }
                    if(topVal >= curVal){
                        result += letters.pop();
                    }
                    else{
                        break;
                    }
                }
                letters.push(placeHolder);
            }
        }
        while(!letters.isEmpty()){
            result += letters.pop();
        }
        return result;
    }
    public static void main(String[] args){
        System.out.println(translate("a+b*(c^d-e)^(f+g*h)-i"));
    }
}
