package days12;

/**
 * @author kenik
 * @date 2026. 12. 8. 오전 11:26:00
 * @subject static 키워드 설명
 * @content 저축(Save) 클래스 선언
 */
public class Ex03 {

	public static void main(String[] args) {
		
		// 클래스 변수는 클래스명.필드명
		// 인스턴스 변수는 객체명.필드명
		// The field Save.rate is not visible
		// System.out.println( Save.rate );
		
		// 클래스명.메서드명()
//		Save.setRate(0.09);
//		System.out.println( Save.getRate() );
			
 
		Save p1 = new Save("이창익", 500000, 0.04);
		Save p2 = new Save("오영범", 1000, 0.04);
		Save p3 = new Save("조래현", 1230000, 0.04);
		Save p4 = new Save("누렁이", 10000000,0.04);
 
//		Save.setRate(0.08);
		
		p1.setRate(0.07);

		p1.dispSave();
		p2.dispSave();
		p3.dispSave();
		p4.dispSave();
	} // main

} // class
