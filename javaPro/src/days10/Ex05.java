package days10;

/**
 * @author kenik
 * @date 2026. 12. 4. 오후 4:14:18
 * @subject 
 * @content
 */
public class Ex05 {

	public static void main(String[] args) {
		
		int x = 10;
		int y = 20;
		
		System.out.printf("[1] x=%d, y=%d\n", x, y);
		
		Ex05 ex = new Ex05();
		ex.swapXY(x, y); // Call By Value
		// Call By Reference
		
		System.out.printf("[2] x=%d, y=%d\n", x, y);
		

	} // main
	
	
	public void swapXY(int x, int y ) {
		System.out.printf("[s-1] x=%d, y=%d\n", x, y);
		int temp = x;
		x = y;
		y = temp;
		System.out.printf("[s-2] x=%d, y=%d\n", x, y);
	}

} // class








