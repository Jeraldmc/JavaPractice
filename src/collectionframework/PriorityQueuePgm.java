package collectionframework;

import java.util.PriorityQueue;
import java.util.Spliterator;

//import collectionclasses.*;

public class PriorityQueuePgm {
	
	public static void main(String[] args) {
		PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
//		Student s = new Student();
//		Actor a = new Actor();
//		Employee e = new Employee();
//		queue.add(s);
//		queue.add(e);
//		queue.add(a);
//		queue.add(null); Null Value not allowed throws an exception -  java.lang.NullPointerException
		queue.add(123);
		queue.add(123);
		queue.add(456);
		queue.add(789);
		queue.add(456);
		System.out.println(queue.toString());
		queue.remove(456);
//		queue.add("Jerry"); Allows only homogeneous values
//		queue.add("Jose");
		//Print in array format
		System.out.println(queue.toString());
		
		//Using this for loop format we can print the vaulues
		for(int i:queue) {
			System.out.println(i);
		}
		
		//Java 8 feature to print values - it is in util package
		Spliterator sp = queue.spliterator();
		sp.forEachRemaining(System.out::println);
		
		//forEach method & System.out:: println - Java8 method reference
		queue.forEach(System.out::println);
		
		
	}

}
