package p009_Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class C008_CollectionsUtilityClass {

//	Collections - is a utility class that provides static methods to operate on collections.
//	Methods: sort(), reverse(), shuffle(), max(), min(), frequency()

	public static void main(String[] args) {

		List<Integer> numberList = new ArrayList<>();
		numberList.add(50);
		numberList.add(20);
		numberList.add(90);
		numberList.add(10);
		numberList.add(20);
		System.out.println("numberList : " + numberList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		1) sort()
		Collections.sort(numberList);
		System.out.println("After Sort : " + numberList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) reverse()
		Collections.reverse(numberList);
		System.out.println("After Reverse : " + numberList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) shuffle()
		Collections.shuffle(numberList);
		System.out.println("After Shuffle : " + numberList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) max()
		System.out.println("Maximum Value : " + Collections.max(numberList));
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		5) min()
		System.out.println("Minimum Value : " + Collections.min(numberList));
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		6) frequency()
		System.out.println("Frequency of 20 : " + Collections.frequency(numberList, 20));
		System.out.println();

//		------------------------------------------------------------------------------------------------

		List<String> languageList = new ArrayList<>();
		languageList.add("Java");
		languageList.add("Selenium");
		languageList.add("API");
		languageList.add("Playwright");
		System.out.println("String List : " + languageList);

		Collections.sort(languageList);
		System.out.println("Sorted String List : " + languageList);
	}
}