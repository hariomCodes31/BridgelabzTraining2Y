import java.util.*;
public class Q8_LongestConsecutiveSequence {
 static int longest(int[] a){
  Set<Integer>s=new HashSet<>();for(int x:a)s.add(x);int best=0;
  for(int x:s)if(!s.contains(x-1)){
   int y=x,len=1;while(s.contains(y+1)){y++;len++;}best=Math.max(best,len);
  }return best;
 }
 public static void main(String[] args){System.out.println(longest(new int[]{100,4,200,1,3,2}));}
}
