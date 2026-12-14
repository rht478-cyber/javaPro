package days12;

// 좌표(위치)를 다루는 클래스: 필드 + 메서드
public class Point {	
	
	// 생성자 0
	public Point() {
		this(10, 20); //매개변수가 2개인 또 다른 생성자를 호출하는 코딩.
		System.out.println("> Default 생성자 호출됨.");
		// 필드 초기화 코딩.
	}
	 


	/*
	
	public Point(int a, int b) {
		System.out.println("> 생성자 2 호출됨.");
		// 필드 초기화 코딩.
		x = a;
		y = b;
	}
	*/
	
	/*public Point(int x, int y) {
		System.out.println("> Default 생성자 호출됨.");
		// 필드 초기화 코딩.
		this.x = x;
		this.y = y;
	} */
	
	public Point(int i) {
		System.out.println("> 생성자 1 호출됨.");
		// 필드 초기화 코딩.
		x = i;
		y = i;
	}

	// 필드(fields)
	private int x;
	private int y;
	
	public Point(int x, int y) {
		System.out.println("> 생성자 2 호출됨.");
		// 필드 초기화 코딩.
		this.x = x;
		this.y = y;
	}
	
	// getter, setter  Alt + Shift + S	
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	// 메서드(methods)
	// p1.dispPoint()
	// p2.dispPoint()
	// 출력할 때의 x, y 값은 호출한 객체 p1또는 p2 객체의 x,y 이다.
	public void dispPoint() {
		System.out.printf("> x = %d, y = %d\n", this.x, this.y);
	}
	
	// int value : 기본형 매개변수
	public void offsetPoint(int value) {
		x = x + value;
		y += value;
	}

	public static Point plus(Point p1, Point p2) {
		int x = p1.x + p2.x;
		int y = p1.y + p2.y;
				
		//Point p = new Point(x, y);
		//return p;
		
		return new Point(x, y);
		
	}
	// 리턴값이 this인 메서드를 선언
	public Point plus(Point p) {
		this.x = this.x + p.x;
		this.y += p.y;
		return this;
		
	}
	
} // class






