package p009_Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class C006_Iterator {

//	A) Iterator(Interface)
//		1) It is used to traverse all Collection elements.
//		2) Traverses only in forward direction.
//		3) Doesn't provide index-based access.
//		4) Methods: hasNext() next() remove()
//	B) ListIterator(Interface) - extends Iterator
//		1) It is used to traverse List only.
//		2) Traverse in both forward & backward direction.
//		3) Provide index information using nextIndex() and previousIndex().
//		4) Methods: hasNext() next() remove() hasPrevious() previous() nextIndex() previousIndex() add() set()

//	Q) Difference between hasNext() & next()
//		1) hasNext() - Checks whether the next element exists.
//		2) next() - Returns the next element.

	public static void main(String[] args) {

		List<String> arrayList = new ArrayList<>();
		arrayList.add("Java");
		arrayList.add("Selenium");
		arrayList.add("API");
		arrayList.add("Playwright");
		System.out.println("arrayList: " + arrayList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		1) Iterator
		Iterator<String> iterator = arrayList.iterator();
		while (iterator.hasNext()) {
			String value = iterator.next();
			System.out.println(value);
		}
		System.out.println();

		Iterator<String> iteratorRemove = arrayList.iterator();
		while (iteratorRemove.hasNext()) {
			String value = iteratorRemove.next();
			if (value.equals("API")) {
				iteratorRemove.remove(); // remove specific value using iterator
			}
		}
		System.out.println("After Remove: " + arrayList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) ListIterator
		ListIterator<String> listIterator = arrayList.listIterator();

//		a) Forward
		while (listIterator.hasNext()) {
			System.out.println(listIterator.next());
		}
		System.out.println();

//		b) Backward
		while (listIterator.hasPrevious()) {
			System.out.println(listIterator.previous());
		}
		System.out.println();

//		c) add
		ListIterator<String> addIterator = arrayList.listIterator();
		addIterator.add("TestNG");
		System.out.println("After Add: " + arrayList);
		System.out.println();

//		d) set
		ListIterator<String> updateIterator = arrayList.listIterator();
		while (updateIterator.hasNext()) {
			String value = updateIterator.next();
			if (value.equals("Java")) {
				updateIterator.set("Java 21");
			}
		}
		System.out.println("After Update: " + arrayList);
	}
}