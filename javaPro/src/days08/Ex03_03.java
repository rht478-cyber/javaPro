package days08;

public class Ex03_03 {

	public static void main(String[] args) {
		String rrn = "660707-1000012";

		boolean check = isValidRrn (rrn);
		
		if (check) {
			System.out.println("올바른 주민등록번호입니다.");
		} else {
			System.out.println("잘못된 주민등록번호입니다.");
			
		}
		
		
		
	}

	private static boolean isValidRrn(String rrn) {
	      
	      // ㅍ = 11-{(2×ㄱ+3×ㄴ+4×ㄷ+5×ㄹ+6×ㅁ+7×ㅂ+8×ㅅ+9×ㅇ+2×ㅈ+3×ㅊ+4×ㅋ+5×ㅌ) % 11}
	      // 즉, 소괄호 안에 있는 것을 계산한 값을 11로 나눠서 나온 나머지를 11에서 뺀 값이 ㅍ이다. (단, 10은 0, 11은 1로 표기한다.)
	      
	      // "830412-1700001"
	      int tot = 0;
	      
	      int [] m = {2,3,4,5,6,7, 0 ,8,9,2,3,4,5};
	      
	      for (int i = 0; i <= 12; i++) {
	         if( i ==  6) continue;
	         tot += Integer.parseInt( rrn.substring(i, i+1) ) * m[i];
	      }
	      
	      /*
	      tot += Integer.parseInt( rrn.substring(0, 1) ) * 2;
	      tot += Integer.parseInt( rrn.substring(1, 2) ) * 3;
	      tot += Integer.parseInt( rrn.substring(2, 3) ) * 4;
	      tot += Integer.parseInt( rrn.substring(3, 4) ) * 5;
	      tot += Integer.parseInt( rrn.substring(4, 5) ) * 6;
	      tot += Integer.parseInt( rrn.substring(5, 6) ) * 7;
	      // Integer.parseInt( rrn.substring(6, 7) )  -  
	      tot += Integer.parseInt( rrn.substring(7, 8) ) * 8;
	      tot += Integer.parseInt( rrn.substring(8, 9) ) * 9;
	      tot += Integer.parseInt( rrn.substring(9, 10) ) * 2;
	      tot += Integer.parseInt( rrn.substring(10, 11) ) * 3;
	      tot += Integer.parseInt( rrn.substring(11, 12) ) * 4;
	      tot += Integer.parseInt( rrn.substring(12, 13) ) * 5;
	      */
	      
	      int ㅍ = (11 - tot % 11) % 10;
	      //if(ㅍ == 10 ) ㅍ = 0;
	      //else if( ㅍ == 11 ) ㅍ = 1;
	      
	      return ㅍ == Integer.parseInt( rrn.substring(13, 14) );
	   
	   
	}

}
