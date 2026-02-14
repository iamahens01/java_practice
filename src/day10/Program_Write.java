package day10;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Program_Write {

	public static void main(String[] args) throws Exception  {
		// TODO Auto-generated method stub
		
		File file= new File("C:\\Users\\Sneha.Saxena\\Desktop\\sept.txt");
		FileWriter fw= new FileWriter(file,true);
		fw.write("\nOriginal should not be lost");
		fw.close();

	}

}
