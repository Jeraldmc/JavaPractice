package collectionframework;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetPgm {
	
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs.add(null);
		hs.add("AAA");
		hs.add(null);
		hs.add(1234);
		hs.add("bbb");
		
		
		Iterator i= hs.iterator();
		
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
	}

}
