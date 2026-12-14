package days07;

import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 1. 오후 2:46:24
 * @subject 
 * @content
 */
public class Ex08 {

	public static void main(String[] args) {
		
		/*
		 * 태양력
		 * 1년: 365.2422일
		 * 
		 * 365.25일
		 * */
		
		int year = getYear();		
		//boolean result =  isLeapYear(year);
		
		//if (result) {
		if (  isLeapYear(year) ) {
			System.out.println("윤년(leap year)");
		} else {
			System.out.println("평년(common year)");
		}
		

	} // main

	private static boolean isLeapYear(int year) {
		if ( year % 4 == 0  && year % 100 != 0 || year % 400 ==0 ) {
			return true;
		} else {
			return false;
		}
	}

	private static int getYear() {
		int year;
		Scanner scanner = new Scanner(System.in);
		
		do {
			System.out.print("> 년도(year) 입력: ");
			year = scanner.nextInt();                // 89			
		} while (!( year >= 1 ));
		
		return year;
	}

} // class
