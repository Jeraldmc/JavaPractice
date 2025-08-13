package collectionframework;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Spliterator;

import collectionclasses.*;

public class LinkedListPrgm {
	public static void main(String[] args) {
		
		LinkedList list=new LinkedList();
		Student s = new Student();
		Employee e=new Employee();
		Actor a= new Actor();
		
		list.add(s);
		list.add(e);
		list.add(a);
		
		list.add(null);
		list.add(1234);
		list.add("Jerry");
		list.add("Jose");
		list.add(null);
		list.add(e);
		System.out.println(list.toString());
		
		Iterator iterator = list.iterator();
		
		while(iterator.hasNext()){
			System.out.println(iterator.next());
		}
		
		//Java 8 feature to print values - it is in util package
		Spliterator sp = list.spliterator();
		sp.forEachRemaining(System.out::println);
				
		//forEach method & System.out:: println - Java8 method reference
		list.forEach(System.out::println);
		
		//forward iteration using ListIterator
		ListIterator li = list.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		
		
		//backward iteration using ListIterator
		while(li.hasPrevious()) {
			li.previous();
		}
				
	}

}
