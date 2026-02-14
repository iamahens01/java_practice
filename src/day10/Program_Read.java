package day10;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Program_Read {

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub
    File file= new File("C:\\Users\\Sneha.Saxena\\Desktop\\sept.txt");
    FileReader fr= new FileReader(file);
    BufferedReader br= new BufferedReader(fr);
    String st;
    while((st=br.readLine())!=null) {
    	System.out.println(st);
    }
	}

}
