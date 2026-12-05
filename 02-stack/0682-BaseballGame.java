// You are keeping track of a baseball game's scores.

// You are given a string array operations, where each element represents an operation.

// There are four possible operations:
// 1. An integer x: Record a new score of x.
// 2. "+": Record a new score that is the sum of the previous two scores.
// 3. "D": Record a new score that is double the previous score.
// 4. "C": Remove the previous score from the record.
// Return the sum of all the scores in the record after performing all the operations.

import java.util.*;
public class Main{
  public static int Solution(String[] operations){
    Stack<Integer>s=new Stack<>();
    for(int i=0;i<operations.length;i++){
      String op=operations[i];
        if(op.equals("C")){
          s.pop();
        }
        else if(op.equals("D")){
          s.push(s.peek()*2);
        }
        else if(op.equals("+")){
          int a=s.pop();
          int b=s.peek();

          s.push(a);
          s.push(a+b);
        }
      else{
        s.push(Integer.parseInt(op));
      }
    }
      int sum=0;
      while(!s.isEmpty()){
        sum=sum+s.pop();
      }
      return sum;
      
      }
public static void main(String[]args){
  String[]operations={"5","2","C","D","+"};
  int result=Solution(operations);
  System.out.print(result);
}
}
