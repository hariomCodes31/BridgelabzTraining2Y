import java.util.*;
public class Q3_StockSpanProblem {
 static int[] span(int[] a){
  int[] ans=new int[a.length];Stack<Integer>s=new Stack<>();
  for(int i=0;i<a.length;i++){
   while(!s.empty()&&a[s.peek()]<=a[i])s.pop();
   ans[i]=s.empty()?i+1:i-s.peek();s.push(i);
  }return ans;
 }
 public static void main(String[] args){
  int[] a={100,80,60,70,60,75,85};
  System.out.println(Arrays.toString(span(a)));
 }
}
