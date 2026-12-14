package days12;

/**
 * @author kenik
 * @date 2026. 12. 8. 오전 7:12:40
 * @subject 
 * @content
 */
public class Ex01 {

	public static void main(String[] args) {
		/*
		 * [생성자]
		 * 1. constructor
		 * 2. 일종의 메서드이다. 
		 * 3. 리턴자료형 X, 메서드이름 반드시 클래스이름하고 동일하다.
		 * 4. 생성자는 인위적으로 호출할 수 없다.
		 * 5. 호출시기: 객체가 생성될 때 자동으로 호출된다.
		 * 6. 역할: 필드 초기화
		 * 7. 생성자는 오버로딩 가능하다.
		 * 8. 생성자는 상속되지 않는다.
		 * 9. 생성자가 하나도 선언되지 않았다면 
		 *    컴파일러가 [default 생성자]를 추가한다. 
		 * */ 
		
		Point p1 = new Point();
		
//		The field Point.x is not visible
//		p1.x = 100;
		p1.setX(100);
		p1.setY(200);
		
		p1.dispPoint();
				
		
		
		System.out.println(" end. ");

	} // main

} // class










