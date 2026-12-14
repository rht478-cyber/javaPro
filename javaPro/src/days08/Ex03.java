package days08;

public class Ex03 {

	public static void main(String[] args) {

		String rrn = "660707-1000012";

		
		//[1]
//		String maskedRrn = toMaskedRRN(rrn, true);
//		System.out.println(maskedRrn);
		
		
		
		//[2]
//		boolean gender = isGender(rrn);
//		System.out.println(gender ? "남자" : "여자");

// 		[3] 생년월일 "1983년 4월 12일"
		String birthday = getBirthday(rrn);
		System.out.println(birthday);



	}

	public static int getCentry(String rrn){
		// 성별 9,0 1800년 1,2,5,6 1900년 3,4,7,8 2000년대 사람 
		String ㅅ = rrn.substring(7,8);
		
		int centry = switch (ㅅ) {
		case "9", "0" -> 1800;
		case "1", "2", "5", "6" -> 1900;
		 default -> 2000;
		
		};
		
		return centry;
	}

	private static String getBirthday(String rrn) {
		// "660707-1000012" -> 1966년 07월 07일 19가 어디서나온거지?
		int centry = getCentry(rrn);
		int year = centry + Integer.parseInt(rrn.substring(0,2));
		int month = Integer.parseInt(rrn.substring(2,4));
		int day = Integer.parseInt(rrn.substring(4,6));
		
		return String.format("%d년 %d월 %d일", year, month, day);
		
	
		
	
	}



	private static boolean isGender(String rrn) {
		// TODO Auto-generated method stub
		String ㅅ = rrn.substring(7,8);
		
		
	/*	switch ( ㅅ ) {
		case "9": case"1":case "3": case"5":case "7":
			return true;

		default:
			return false;
		} */
		
		return switch (ㅅ) {
		case "9", "1", "3", "5", "7" -> true;
		default -> false;
		};
		
	}
	private static String toMaskedRRN(String rrn, boolean type) {

		if (type) {
			String [] rrnArr = rrn.split("-");
			return rrnArr[0] + "-******";

		} else {

			String rrn8 = rrn.substring(0,8);
			return rrn8 + "*******";
		}
	
	


	}

}
