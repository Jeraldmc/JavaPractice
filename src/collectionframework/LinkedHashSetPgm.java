package collectionframework;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetPgm {
	public static void main(String[] args) {
	Set linkset = new LinkedHashSet();
	linkset.add(null);
	linkset.add("aaa");
	linkset.add("bbb");
	linkset.add(null);
	linkset.add(123);
	linkset.add(456);
	
	Iterator i = linkset.iterator();
	
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	
}
}
