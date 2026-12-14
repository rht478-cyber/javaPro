package com.utill;

public class MyCalendar {

	// 다른 패키지에서도 쓸 수 있도록 private -> public으로 변경!
	public static boolean isLeapYear(int year) {
		if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
			return true;
		} else {
			return false; // 1. else 블록 안에 return false; 추가!
		}
	} // 2. isLeapYear 메서드 닫는 중괄호 추가!

} // MyCalendar 클래스 닫는 중괄호

