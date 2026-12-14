package days12;


public class Ex09_02 {

	public static void main(String[] args) {

		
		//좌표 10개 필요
/*		Point [] points = new Point[3];
		points[0] = new Point(1,2);
		points[1] = new Point(3,4);
		points[2] = new Point(5,6); */
		
		Point [] points = {
				new Point(1,2),
				new Point(3,4),
				new Point(5,6)};
		
		
		for (int i = 0; i < points.length; i++) {
			points[i].dispPoint();
		}
		



	} // main


} // class
