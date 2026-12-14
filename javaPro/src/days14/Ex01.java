package days14;

public class Ex01 {

	public static void main(String[] args) {
		
		Circle c = new Circle(10); // Cirle -> Circle 수정
		double area = c.getArea();
		System.out.println( area );

	}

}

class Shape {
	public Shape() {
		System.out.println("> Shape 디폴트 생성자 호출됨.");
	}

	public double getArea() {
		System.out.println("도형의 면적을 계산해서 반환하는 메서드.");
		return 0.0;
	}
} // ◀ Shape 클래스가 여기서 먼저 닫혀야 합니다!

// Shape 바깥으로 꺼내고 첫 글자를 대문자 Circle로 수정
class Circle extends Shape {
	
	int radius;
	static final double PI = 3.141592;
	
	public Circle() {
		super();
	}

	public Circle(int radius) {
		super();
		this.radius = radius;
	}

	@Override
	public double getArea() {
		return PI * radius * radius;
	}
}

class Triangle extends Shape {

	int width;
	int height;
	
	public Triangle() {
		super();
		System.out.println("> Triangle 디폴트 생성자 호출됨.");
	}
	
	@Override
	public double getArea() {
		System.out.println("Triangle의 면적을 계산해서 반환하는 메서드.");
		return (double)1/2*width*height;
	}
}
