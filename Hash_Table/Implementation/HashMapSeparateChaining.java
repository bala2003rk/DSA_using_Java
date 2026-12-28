package Hash_Table.Implementation;
import java.util.*;

public class HashMapSeparateChaining {
  private static class Entry{ String key; int value; Entry(String k,int v){key=k;value=v;} }
  private final java.util.LinkedList<Entry>[] buckets;
  @SuppressWarnings("unchecked")
  public HashMapSeparateChaining(int capacity){ buckets=new java.util.LinkedList[capacity]; }
  private int index(String key){ return Math.floorMod(key.hashCode(), buckets.length); }
  public void put(String key,int value){ int i=index(key); if(buckets[i]==null)buckets[i]=new java.util.LinkedList<>(); for(Entry e:buckets[i])if(e.key.equals(key)){e.value=value;return;} buckets[i].add(new Entry(key,value)); }
  public Integer get(String key){ int i=index(key); if(buckets[i]==null)return null; for(Entry e:buckets[i])if(e.key.equals(key))return e.value; return null; }
  public static void main(String[] args){ HashMapSeparateChaining m=new HashMapSeparateChaining(10); m.put("key",1); System.out.println(m.get("key")); }
}
