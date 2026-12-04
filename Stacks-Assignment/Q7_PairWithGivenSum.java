import java.util.*;
public class Q7_PairWithGivenSum {
 static boolean find(int[] a,int target){
  Set<Integer>s=new HashSet<>();
  for(int x:a){if(s.contains(target-x)){System.out.println((target-x)+" + "+x+" = "+target);return true;}s.add(x);}
  return false;
 }
 public static void main(String[] args){
  if(!find(new int[]{2,7,11,15},9))System.out.println("Pair not found.");
 }
}
