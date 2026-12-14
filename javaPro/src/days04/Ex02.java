package days04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex02 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String a = "조래현";
		String b;
		
		System.out.print("b 입력: ");
		b = br.readLine();
		
		System.out.println( a.equals(b) ? "같다" : "다르다" );
		
		
		
		
		
		
		

	} //main

} // class
