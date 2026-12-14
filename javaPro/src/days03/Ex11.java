package days03;

public class Ex11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	boolean gender;
	//	gender = false;

		// 수정 전: System.out.println("성별: %s \n, gender ? "남자":"여자");
		// 수정 후: println -> printf, 따옴표 위치 수정, 삼항 연산자 괄호 묶기
		//System.out.printf("성별: %s \n", (gender ? "남자" : "여자"));
		
		
		
		int score = 75;
		System.out.printf("결과: %s \n", ( score >= 60 ? "합격" : "불합격" ));


		

		
	}

}
