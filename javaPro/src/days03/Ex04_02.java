package days03;


/**
 * @author oc
 * @date 2026. 11. 25. 오전 10:33:09
 * @subject local variable (지역변수)
 * @content
 */


public class Ex04_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int age = 10;
	      
	      // {} 범위(영역) 연산자
	      {
	         String name = "조래현";
	         System.out.println(name);
	      }
	      
	      // String name = "조래현";
	      
	      {
	          //System.out.println(name);
	      }
	      
	      // name cannot be resolved to a variable
	      //System.out.println(name);

	}

}
