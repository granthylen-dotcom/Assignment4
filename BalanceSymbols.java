import java.util.HashMap;
import java.util.Stack;
import java.util.Map;
public class BalanceSymbols {
    public static String balance(String s){
        Stack<String> openingSym = new Stack<>();
        Map<String, String> symbols = new HashMap<>();
        symbols.put(")", "(");
        symbols.put("}", "{");
        symbols.put("]", "[");
        symbols.put(">", "<");
        symbols.put("?", "¿");
        for(int i = 0; i < s.length(); i++){
            String placeHolder = s.substring(i,i+1);
            if(symbols.containsKey(placeHolder)){
                if(openingSym.empty()){
                    return "NO";
                }
                if(!symbols.get(placeHolder).equals(openingSym.pop())){
                    return "NO";
                }
            }
            else if(symbols.containsValue(placeHolder)){
                openingSym.push(placeHolder);
            }
        }
        if(!openingSym.empty()){
            return "NO";
        }
        else{
            return "YES";
        }
    }
    public static void main(String[] args){
        System.out.println(balance("{[()]}"));
        System.out.println(balance("{[(])}¿"));
        System.out.println(balance("{{[[(()<>)]]}}"));
    }
}
