package collectionframework;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapPgm {
	
	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(10,  "Jerry");
		map.put(20,  "Jose");
		System.out.println(map.toString());		
		
		for(Integer i : map.keySet()) {
			System.out.println(i);
		}
		
		for(String s: map.values()) {
			System.out.println(s);
		}
		
		for(Entry<Integer, String> val : map.entrySet()) {
			System.out.println(val);
			System.out.println("Key: "+val.getKey()+" "+"Values: "+val.getValue());
		}
		
		Set<Entry<Integer, String>> s1 = map.entrySet();
		Iterator<Entry<Integer, String>> i1= s1.iterator();
		
		while(i1.hasNext()) {
			System.out.println(i1.next());
		}
		
		
	}
}
