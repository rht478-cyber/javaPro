package days08;

import java.util.Date;

public class Ex03_02 {

	public static void main(String[] args) {
		String rrn = "660707-1000012";
		
		int age = getCountingAge(rrn); // 한국나이
		int americanAge = getAmericanAge(rrn); // 만 나이
		
		System.out.printf("한국나이: %d세\n", age);
		System.out.printf("만나이: %d세\n", americanAge);
	}

	private static int getAmericanAge(String rrn) {
		Date d = new Date();
		int currentYear = d.getYear() + 1900;
		int birthYear = Ex03.getCentry(rrn) + Integer.parseInt(rrn.substring(0, 2));
		
		// 생일이 지났으면(true) 0을 빼고, 안 지났으면(false) 1을 뺌
		int americanAge = currentYear - birthYear - (isBirthdayPassed(rrn) ? 0 : 1);
		
		return americanAge;
	}
	
	public static boolean isBirthdayPassed(String rrn) {
		Date d = new Date();
		int currentMonth = d.getMonth() + 1;
		int currentDay = d.getDate();

		int birthmonth = Integer.parseInt(rrn.substring(2, 4));
		int birthday = Integer.parseInt(rrn.substring(4, 6));
		
		if (birthmonth < currentMonth || (birthmonth == currentMonth && birthday <= currentDay)) {
			return true;  // 생일 지남
		} else {
			return false; // 생일 안 지남 (세미콜론 추가)
		}
	}
										
	private static int getCountingAge(String rrn) {
		Date d = new Date();
		int birthday = Ex03.getCentry(rrn) + Integer.parseInt(rrn.substring(0, 2));
		int currentYear = d.getYear() + 1900; 
		
		return currentYear - birthday + 1;
	}

}

