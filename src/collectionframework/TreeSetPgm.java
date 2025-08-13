package collectionframework;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetPgm {
public static void main(String[] args) {
	Set treeset = new TreeSet();
//	treeset.add(null); - Nullpointer exception
//	treeset.add("AAA"); - classcastexception
//	treeset.add(null);
//	treeset.add("AAA");
//	treeset.add("BBB");
	treeset.add(123);
	treeset.add(456);
	treeset.add(000);
	
	Iterator i = treeset.iterator();
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	
	
	
}
}
