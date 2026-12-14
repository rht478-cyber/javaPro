package days11;

import days10.Car; // 다른 패키지 클래스 불러오기


public class Ex01 {

	public static void main(String[] args) {
		// 자료형 변수명;
		
		
		Car myCar = new Car();//객체 선언 + 생성
		myCar.name = "k9";// 필드에 값 넣기
		System.out.printf( myCar.name );
		
		myCar.dispCarInfo();

		//차량정보를 출력하는 메서드를 호출하는 코딩
		
		 //메서드 호출하기
		
		{
			int age = 10;
			System.out.println();
		}
		
	}  

}



/*
* 1. 객체, 클래스, 인스턴스 개념
* 2. OOP
* 	 OOP의 특징
**3. 클래스의 구성요소
*    클래스의 선언 형식
**4. Car 클래스의 myCar 객체 선언만 하는 코딩을 하세요.
*     
**
*
**
*
*/