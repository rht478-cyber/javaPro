package days02;

public class Ex06 {

	// 각 이름, 등급, 나이, 키 변수를 선언하고 
    // 임의의 값으로 초기화하여 아래 출력형식으로 출력하는 코딩을 하세요.
    // [출력형식]
    // 이름: "이창익", 등급: 'B', 나이: 20살, 키: 184.32cm
	
	
	public static void main(String[] args) {
		
		String name = "조래현";
		char grade = 'A';
		int age = 20;
		double height = 184.32;
		
		System.out.print("이름 : \"" + name + "\", ");
		System.out.print("등급 : \'" + grade + "\'등급, ");
		System.out.print("나이 : " + age + "살, ");
		System.out.print("키 : " + height + "cm\n");
		
		// %s , %c , %d , %f
		
	    System.out.printf("이름 : \"%s\", 등급 : '%c'등급, 나이 : %d살, 키 : %.2fcm\n", name, grade, age, height);
		
		
	
		
		
		
	}
}



