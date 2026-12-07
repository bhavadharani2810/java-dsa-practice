import java.util.*;
class Main{
    public static boolean Solution(int[]arr){
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            while(set.contains(arr[i])){
                return true;
            }
            set.add(arr[i]);
        }
        return false;
        
    }
    public static void main(String[]args){
        int[]arr={1,2,3,4,1};
        System.out.print(Solution(arr));
    }
}
