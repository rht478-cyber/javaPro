package days11;

import days10.Car;

public class Ex03 {

	public static void main(String[] args) {
		Point p = new Point();
		p.x = 10;
		p.y = 20;
		
		System.out.printf("[1] x=%d, y=%d\n", p.x, p.y);
		swapXy(p);
		System.out.printf("[2] x=%d, y=%d\n", p.x, p.y);

	}

	private static void swapXy(Point p) {
		int temp = p.x;
		p.x = p.y;
		p.y = temp;
		
	}

}


class Point{
	int x;
	int y;
}
