import java.util.*;
public class Main{
    public static String Solution(String s){
    Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='*'){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else{
                stack.push(ch);
            }
        }
        String res="";
        while(!stack.isEmpty()){
        res=stack.pop()+res;
            
        }
        return res;
                

            }
    
    public static void main(String[]args){
        String s="leet**cod*e";
        System.out.print(Solution(s));
    }
}
