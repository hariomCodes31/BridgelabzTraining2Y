import java.util.Stack;
public class Q2_SortStackUsingRecursion {
 static void insert(Stack<Integer>s,int x){
  if(s.empty()||s.peek()<=x){s.push(x);return;}
  int t=s.pop();insert(s,x);s.push(t);
 }
 static void sort(Stack<Integer>s){
  if(s.empty())return;int x=s.pop();sort(s);insert(s,x);
 }
 public static void main(String[] args){
  Stack<Integer>s=new Stack<>();s.push(3);s.push(1);s.push(4);s.push(2);
  System.out.println("Before: "+s);sort(s);System.out.println("After: "+s);
 }
}
