import java.util.*;
public class Q6_AllSubarraysWithZeroSum {
 static void print(int[] a){
  Map<Integer,List<Integer>>m=new HashMap<>();int sum=0;boolean found=false;
  m.put(0,new ArrayList<>());m.get(0).add(-1);
  for(int i=0;i<a.length;i++){
   sum+=a[i];
   if(m.containsKey(sum))for(int start:m.get(sum)){
    System.out.println((start+1)+" to "+i);found=true;
   }
   m.putIfAbsent(sum,new ArrayList<>());m.get(sum).add(i);
  }
  if(!found)System.out.println("No zero-sum subarray.");
 }
 public static void main(String[] args){print(new int[]{3,4,-7,1,3,3,1,-4});}
}
