import java.util.Stack;
public class Q1_QueueUsingTwoStacks {
 static class MyQueue {
  Stack<Integer> in=new Stack<>(), out=new Stack<>();
  void enqueue(int x){in.push(x);}
  int dequeue(){move(); if(out.empty()) throw new RuntimeException("Queue empty"); return out.pop();}
  int peek(){move(); if(out.empty()) throw new RuntimeException("Queue empty"); return out.peek();}
  void move(){if(out.empty()) while(!in.empty()) out.push(in.pop());}
  boolean isEmpty(){return in.empty()&&out.empty();}
 }
 public static void main(String[] args){
  MyQueue q=new MyQueue(); q.enqueue(10);q.enqueue(20);q.enqueue(30);
  System.out.println(q.dequeue());System.out.println(q.peek());q.enqueue(40);
  while(!q.isEmpty())System.out.println(q.dequeue());
 }
}
