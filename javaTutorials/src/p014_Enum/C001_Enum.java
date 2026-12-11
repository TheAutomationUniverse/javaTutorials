package p014_Enum;

public class C001_Enum {

//	Enum (Enumeration)
//	1) Enum is a special data type used to store a fixed set of constants.
//	2) Constants are public static final by default.
//	3) Improves type safety.
//	4) Commonly used for fixed values.

	public static void main(String[] args) {

//		values()
		System.out.println("All Browsers");
		for (Browser value : Browser.values()) {
			System.out.println(value);
		}
		System.out.println();

//		------------------------------------------------------------------------------------------------

		Browser browser = Browser.CHROME;
		System.out.println("Selected Browser: " + browser);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		ordinal() - To get the position of enum constant
		System.out.println("Ordinal of CHROME: " + Browser.CHROME.ordinal());
		System.out.println("Ordinal of EDGE: " + Browser.EDGE.ordinal());
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		valueOf() - get the value of specified string if it's exist as enum constant
		System.out.println(Browser.valueOf("EDGE"));
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		Switch with Enum
		switch (browser) {
		case CHROME:
			System.out.println("Launching Chrome");
			break;
		case FIREFOX:
			System.out.println("Launching Firefox");
			break;
		case EDGE:
			System.out.println("Launching Edge");
			break;
		case SAFARI:
			System.out.println("Launching Safari");
			break;
		}
	}
}

// Enum
enum Browser {
	CHROME, FIREFOX, EDGE, SAFARI
}