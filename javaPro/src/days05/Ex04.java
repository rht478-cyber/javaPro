package days05;

/**
 * @author kenik
 * @date 2026. 11. 27. 오후 12:15:07
 * @subject 
 * @content
 */
public class Ex04 {

	public static void main(String[] args) {
		
		// 0.0 <= 실수double Math.random(); < 1.0
//		for (int i = 1; i <= 10; i++) {			
//			System.out.println( Math.random() );
//		}
		
		// 0.0*45 <= double Math.random()*45 < 1.0*45
		// 0   <=   (int)(Math.random()*45) < 45
		// 0+1   <=   (int)(Math.random()*45)+1 < 45+1
		//  1 <= (int)(Math.random()*45)+1 < 46
		
		for (int i = 1; i <= 6; i++) {		
			int lottoNumber = (int)(Math.random()*45)+1;
			System.out.println( lottoNumber );
		}
		

	} // main

} // class




// [45]  중복체크X
// 45  중복체크O, 45  중복체크O, [23] 중복체크X
// 45  중복체크O, 23  중복체크O, [2] 중복체크X
// 32









