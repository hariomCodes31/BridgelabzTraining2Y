public class Q5_CircularTourProblem {
 static int start(int[] petrol,int[] distance){
  if(petrol.length==0||petrol.length!=distance.length)return -1;
  int s=0,balance=0,deficit=0;
  for(int i=0;i<petrol.length;i++){
   balance+=petrol[i]-distance[i];
   if(balance<0){deficit+=balance;s=i+1;balance=0;}
  }
  return balance+deficit>=0&&s<petrol.length?s:-1;
 }
 public static void main(String[] args){
  int[] p={4,6,7,4},d={6,5,3,5};
  System.out.println("Starting pump index: "+start(p,d));
 }
}
