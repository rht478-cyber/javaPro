package days13;

import days11.Person;

/**
 * @author kenik
 * @date 2026. 12. 9. 오후 2:34:15
 * @subject 
 * @content
 *          [클래스들 간의 관계]
 *          1. 집합(소속) 관계: 완성품 -   부품 객체관계
 *                           자동차      엔진부품
 *                           has-a 관계
 *                           Car.java  Engine.java
 *                           
 *          2. 상속 관계: is-a 관계
 *    
 */
public class Ex06 {

	public static void main(String[] args) {
		Engine engine = new Engine();
		Car myCar = new Car(engine); // 생성자를 사용한 의존성 주입(DI)		  
		myCar.speedUp(100);
		
		Engine newEngine = new Engine();
		myCar.setEngine(newEngine);// setter를 사용한 의존성 주입(DI)
		
		int speed = myCar.getEngine().speed;
		System.out.println("myCar speed: " + speed );

		System.out.println(" end. ");

	} // main

} // class












