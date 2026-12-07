package p009_Collections;

import java.util.ArrayList;
import java.util.List;

public class C009_Generics {

//	Generics - allow us to specify the type of data that a class, interface, or method can work with.
//	1) Provides type safety.
//	2) Provides compile-time checking.
//	3) Eliminates explicit type casting.

//	Diamond Operator - <>

	public static void main(String[] args) {

//		Without Generics
		ArrayList arrayList = new ArrayList();
		arrayList.add("Java");
		arrayList.add(101);
		arrayList.add(true);
		System.out.println("Without Generics : " + arrayList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		With Generics
		List<String> languageList = new ArrayList<>();
		languageList.add("Java");
		languageList.add("Selenium");
		languageList.add("API");
//		languageList.add(100); // Compile Error
		System.out.println("String List : " + languageList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

		List<Integer> numberList = new ArrayList<>();
		numberList.add(10);
		numberList.add(20);
		numberList.add(30);
		System.out.println("Integer List : " + numberList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		Generic Method Example
		printData("Java");
		printData(100);
		printData(true);
	}

//	Generic Method - A method that works with different data types using type parameters.
	public static <T> void printData(T value) {
		System.out.println("Value : " + value);
	}
}