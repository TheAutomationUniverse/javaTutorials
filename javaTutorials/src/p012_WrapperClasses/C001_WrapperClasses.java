package p012_WrapperClasses;

import java.util.ArrayList;
import java.util.List;

public class C001_WrapperClasses {

//	Wrapper Class - Convert primitive data type into Object - Required because Collections store Objects only.

//	Primitive	Wrapper
//	byte		Byte
//	short		Short
//	int			Integer
//	long		Long
//	float		Float
//	double		Double
//	char		Character
//	boolean		Boolean

//	Key Concepts:
//	1) Boxing			- Primitive → Wrapper
//	2) Unboxing			- Wrapper → Primitive
//	3) Autoboxing		- Automatic Primitive → Wrapper
//	4) Auto-Unboxing	- Automatic Wrapper → Primitive

	public static void main(String[] args) {

//		1) Boxing
		int primitiveInt = 10;
		Integer wrapperInteger = Integer.valueOf(primitiveInt);
		System.out.println("Boxing : " + wrapperInteger);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) Unboxing
		Integer wrapperNumber = 100;
		int primitiveNumber = wrapperNumber.intValue();
		System.out.println("Unboxing : " + primitiveNumber);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) Autoboxing
		int number = 50;
		Integer autoBoxing = number;
		System.out.println("Autoboxing : " + autoBoxing);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) Auto-Unboxing
		Integer autoWrapper = 500;
		int autoPrimitive = autoWrapper;
		System.out.println("Auto-Unboxing : " + autoPrimitive);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		5) Collections with Wrapper Classes
		List<Integer> numberList = new ArrayList<>();
		numberList.add(10);
		numberList.add(20);
		numberList.add(30);
		System.out.println("Integer List : " + numberList);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		6) Parsing String
		String stringNumber = "100";
		int convertedNumber = Integer.parseInt(stringNumber);
		System.out.println("Converted Number : " + convertedNumber);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		7) valueOf()
		String value = "200";
		Integer convertedValue = Integer.valueOf(value);
		System.out.println("valueOf() : " + convertedValue);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		8) toString()
		Integer integerObject = 500;
		String convertedString = integerObject.toString();
		System.out.println("toString() : " + convertedString);
	}
}