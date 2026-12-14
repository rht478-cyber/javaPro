package days12;

/**
 * @author kenik
 * @date 2026. 12. 8. 오후 12:37:58
 * @subject 
 * @content
 */
public class Ex04 {

	public static void main(String[] args) {
		
		// 클래스명.정적메서드명()
//		Ex04.sum(2, 3);
//        sum(2, 3);

        // 객체명.인스턴스메서드명()
        Ex04 obj = new Ex04();
        obj.sum(2, 3);
	} // main
	
//	public static int sum(int a, int b) {
//		return a+b;
//	}
	
	public int sum(int a, int b) {
		return a+b;
	}

} // class
