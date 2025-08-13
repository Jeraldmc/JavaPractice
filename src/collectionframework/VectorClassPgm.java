package collectionframework;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.Vector;
import collectionclasses.*;

public class VectorClassPgm {
	public static void main(String[] args) {
		Vector vector = new Vector();
		Student s1 = new Student();
		Employee e1 = new Employee();
		Actor a1 = new Actor();
		
		vector.add(s1);
		vector.add(e1);
		vector.add(a1);
		vector.add(null);
		vector.add("Qwerty");
		vector.add(null);
		vector.add(2345);
		vector.add(s1);
		
		//Print the values using Iterator interface
		Iterator iterator = vector.iterator();		
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		//Using 
		Spliterator s = vector.spliterator();
		s.forEachRemaining(System.out::println);
		
		
		
		
}
}
