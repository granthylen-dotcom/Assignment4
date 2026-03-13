import java.util.Stack;

public class DecodeString {
    public static String decode(String s){
        Stack<Integer> nums = new Stack<>();
        Stack<String> letters = new Stack<>();
        String result = "";
        String placeHolder = "";
        int multiply = 0;
        int repeat = 0;
        for(int i = 0; i < s.length(); i++){
            placeHolder = s.substring(i,i+1);
            if(placeHolder.matches("\\d+")){
                multiply = 0;
                while(placeHolder.matches("\\d+")){
                    int place2 = Integer.parseInt(placeHolder);
                    multiply = 10 * multiply + place2;
                    i++;
                    placeHolder = s.substring(i,i+1);
                }
                i--;
                nums.push(multiply);
            }
            else if(placeHolder.contains("[")){
                letters.push(result);
                result = "";
            }
            else if(placeHolder.contains("]")){
                String place3 = result;
                result = letters.pop();
                repeat = nums.pop();
                for(int j = 0; j < repeat; j++){
                    result += place3;
                }
            }
            else{
                result += placeHolder;
            }
        }
        return result;
    }
    public static void main(String[] args){
        System.out.println(decode("3[a]2[bc]"));
        System.out.println(decode("3[a2[c]]"));
        System.out.println(decode("2[abc]3[cd]ef"));;
    }

}
