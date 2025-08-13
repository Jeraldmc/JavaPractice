package collectionframework;

import java.util.ArrayList;
import java.util.Iterator;
import collectionclasses.*;

public class ArrayListPorgram {
	public static void main(String[] args) {
		ArrayList arraylist = new ArrayList();
		Student s = new Student();
		Employee e = new Employee();
		Actor a = new Actor();
		arraylist.add(s);
		arraylist.add(e);
		arraylist.add(a);
		arraylist.add(null);
		arraylist.add("AAA");
		arraylist.add(1234);
		arraylist.add("AAA");
		
		Iterator iterator = arraylist.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}

}
