public class Q9_CustomHashMap {
 static class MyHashMap {
  static class Entry {int key,value;Entry next;Entry(int k,int v){key=k;value=v;}}
  Entry[] table;
  MyHashMap(int size){table=new Entry[size];}
  int index(int key){return Math.floorMod(key,table.length);}
  void put(int key,int value){
   int i=index(key);Entry p=table[i];
   while(p!=null){if(p.key==key){p.value=value;return;}p=p.next;}
   Entry e=new Entry(key,value);e.next=table[i];table[i]=e;
  }
  Integer get(int key){Entry p=table[index(key)];while(p!=null){if(p.key==key)return p.value;p=p.next;}return null;}
  boolean remove(int key){
   int i=index(key);Entry p=table[i],prev=null;
   while(p!=null){if(p.key==key){if(prev==null)table[i]=p.next;else prev.next=p.next;return true;}prev=p;p=p.next;}
   return false;
  }
  void display(){for(int i=0;i<table.length;i++){System.out.print(i+": ");for(Entry p=table[i];p!=null;p=p.next)System.out.print(p.key+"="+p.value+" -> ");System.out.println("null");}}
 }
 public static void main(String[] args){
  MyHashMap m=new MyHashMap(5);m.put(1,100);m.put(6,600);m.put(2,200);
  System.out.println(m.get(1));m.remove(6);m.display();
 }
}
