package p010_Java8Features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class C001_Java8Features {

//	Java 8 Features ?
//	A) Functional Interface
//		1) Contains exactly one abstract method.
//		2) Can contain multiple default/static methods.
//		3) Introduced mainly for Lambda Expressions.
//		4) To declare an Interface as Functional Interface use @FunctionalInterface annotation.
//	B) Lambda Expression - Used to provide implementation of Functional Interface.
//	C) Stream API - Processes data in a functional and declarative way.
//		1) Common methods: forEach(), filter(), distinct()
//	D) Method Reference - Shorthand of Lambda Expression | Syntax - ClassName::methodName
//	E) Predicate - A predefined Functional Interface that evaluates a condition using test() method and returns boolean.
//		1) Common methods: test(), and(), or(), negate() 

//	Difference Between Collection and Stream
//		Collection					Stream
//		Stores Data					Processes Data
//		Can Add/Remove				Cannot Modify Source
//		Uses External Iteration		Uses Internal Iteration

//	Q) What is Internal Iteration ?
//	A) stream().forEach() - Java handles iteration.

//	Q) What is External Iteration ?
//	A) for, for-each, iterator - Programmer handles iteration.

	public static void main(String[] args) {
//		Lambda Expression - For Custom Functional Interface
		Calculate calculate = (a, b) -> a + b;
		System.out.println("Addition: " + calculate.addition(10, 20));
		calculate.display(); // calling default method of Functional Interface
		Calculate.show(); // calling static method of Functional Interface
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		Stream API
		List<Integer> numberList = Arrays.asList(10, 20, 30, 40, 50);
		System.out.println("Numbers Greater Than 25");
		numberList.stream().filter(number -> number > 25).forEach(System.out::println);
		System.out.println("Distinct Numbers");
		Arrays.asList(10, 20, 20, 30, 30, 40).stream().distinct().forEach(System.out::println);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		Method Reference
		numberList.forEach(System.out::println);
//		Lambda Expression - For Built-In Functional Interface
		numberList.forEach(number -> System.out.println(number));
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		Predicate
		Predicate<Integer> evenNumber = number -> number % 2 == 0;
		System.out.println(evenNumber.test(10));
		System.out.println(evenNumber.test(15));

		Predicate<Integer> greaterThanTen = number -> number > 10;
		System.out.println(evenNumber.and(greaterThanTen).test(20));
		System.out.println(evenNumber.or(greaterThanTen).test(15));
		System.out.println(evenNumber.negate().test(11));
	}
}

//Functional Interface
@FunctionalInterface
interface Calculate {
	int addition(int a, int b); // only one abstract method

//	Compile Error - Invalid '@FunctionalInterface' annotation; Calculate is not a functional interface
//	int addition2(int a, int b);

	default void display() {
		System.out.println("Default Method");
	}

	static void show() {
		System.out.println("Static Method");
	}
}