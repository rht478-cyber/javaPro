package days11;

import days10.Car;

public class Ex02_02 {

	public static void main(String[] args) {
		// 클래스의 복사(copy)와 복제(clone)
		Car c1 = new Car();
		
		Ex02_02 obj = new Ex02_02();
		obj.classCopy(c1);
	
		
		System.out.println(c1.name);
	}

	private void classCopy(Car c1) {
		c1.name = "KKK";
		System.out.println("> 클래스 복사 메서드 호출됨.");
		
	}

	public void classCoppy() {
		// TODO Auto-generated method stub
		
	}

}
