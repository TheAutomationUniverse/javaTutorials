package p015_FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class C001_FileHandling {

//	File - Used to represent file or folder.
//	FileWriter - Creates and Writes data to file.
//	BufferedWriter - Provides faster writing.
//	FileReader - Reads file character by character.
//	BufferedReader - Reads file line by line. Faster than FileReader

	public static void main(String[] args) throws IOException {

		String filePath = "D:\\Aniket\\Study Material\\The Automation Universe\\Repositories\\javaTutorials\\javaTutorials\\src\\p015_FileHandling\\testData.txt";

//		1) File
		File file = new File(filePath);
		System.out.println("File Exists: " + file.exists());
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) FileWriter
		FileWriter fileWriter = new FileWriter(filePath);
		fileWriter.write("Java\n");
		fileWriter.write("Selenium\n");
		fileWriter.write("Playwright\n");
		fileWriter.close();
		System.out.println("Data Written Using FileWriter");
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) BufferedWriter - here true is used to enable append mode
		BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filePath, true));
		bufferedWriter.write("API Testing");
		bufferedWriter.newLine();
		bufferedWriter.close();
		System.out.println("Data Written Using BufferedWriter");
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) FileReader
		FileReader fileReader = new FileReader(filePath);
		int character;
		System.out.println("Reading Using FileReader");
		while ((character = fileReader.read()) != -1) {
			System.out.print((char) character);
		}
		fileReader.close();
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		5) BufferedReader
		BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));
		String line;
		System.out.println("Reading Using BufferedReader");
		while ((line = bufferedReader.readLine()) != null) {
			System.out.println(line);
		}
		bufferedReader.close();
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		File Information
		System.out.println("File Name: " + file.getName());
		System.out.println("Absolute Path: " + file.getAbsolutePath());
		System.out.println("File Length: " + file.length() + " bytes");
	}
}