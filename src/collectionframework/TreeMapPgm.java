package collectionframework;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class TreeMapPgm {
public static void main(String[] args) {
	Map<Integer, String> map = new TreeMap<Integer, String>();
	map.put(10, "Ann");
	map.put(10,"Ban");
	map.put(20,  "CAN");
//	map.put(null, null); - Null pointer
	map.put(30,  null);
	map.put(10, "Dan");
	System.out.println(map.toString());
	
	for(Integer i: map.keySet()) {
		System.out.println(i);
	}
	
	for(String s: map.values()) {
		System.out.println(s);
	}
	
	for(Entry<Integer, String> e :map.entrySet() ) {
		System.out.println(e);
	}
}

}
