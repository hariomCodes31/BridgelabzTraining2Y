import java.util.*;
public class Q4_SlidingWindowMaximum {
 static int[] maxWindow(int[] a,int k){
  if(k<1||k>a.length)return new int[0];
  int[] ans=new int[a.length-k+1];Deque<Integer>d=new ArrayDeque<>();
  for(int i=0;i<a.length;i++){
   while(!d.isEmpty()&&d.peekFirst()<=i-k)d.pollFirst();
   while(!d.isEmpty()&&a[d.peekLast()]<=a[i])d.pollLast();
   d.offerLast(i);if(i>=k-1)ans[i-k+1]=a[d.peekFirst()];
  }return ans;
 }
 public static void main(String[] args){
  int[] a={1,3,-1,-3,5,3,6,7};
  System.out.println(Arrays.toString(maxWindow(a,3)));
 }
}
