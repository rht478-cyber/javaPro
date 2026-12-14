package days05;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Ex01 {

	public static void main(String[] args) throws NumberFormatException, IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		
		System.out.print(">정수(n) 입력:");
		int n = Integer.parseInt(br.readLine());
		

		if (n % 2 == 0) {
			System.out.println("Even number");
		}
		
		if (n % 2 == 1) {
			System.out.println("Odd number");
			
		
		}

		


	}

}
