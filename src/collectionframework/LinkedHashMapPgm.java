package collectionframework;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class LinkedHashMapPgm {
	public static void main(String[] args) {
		Map<Integer, String> m = new LinkedHashMap<Integer, String>();
		m.put(10, "Ram");
		m.put(20,"Sam");
		m.put(30, "Tom");
		System.out.println(m.toString());
		
		for(Integer i : m.keySet()) {
			System.out.println(i);
		}
		
		for(String s : m.values()) {
			System.out.println(s);
		}
		
		Set<Entry<Integer, String>> s1 = m.entrySet();
		Iterator i = s1.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
		
	}

}
