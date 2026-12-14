package days05;

import java.io.IOException;
import java.util.Scanner;

public class Ex01_02 {
	public static void main(String[] args) throws NumberFormatException, IOException {
		Scanner scanner = new Scanner(System.in);

		System.out.print("> 정수 입력: ");
		int n = scanner.nextInt();

		switch (n % 2) {
		case 0 -> System.out.println("Even Number");
		default -> System.out.println("Odd Number");
		}

		System.out.println("end");
	} // <-- main 메서드 닫는 괄호


}