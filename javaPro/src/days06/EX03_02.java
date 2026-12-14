package days06;

public class EX03_02 {

	public static void main(String[] args) {


		// 자료형 [] 변수명 = new 자료형 [배열크기];

		String [] names = new String [10];
		names[3] = "이창익";
		System.out.println(names[3]);
		
		// 배열 크기를 알아올떄는 코딩 : 배열명.length 
		System.out.println( names.length );
		
		// 마지막 요소에 본이이름을 할당하고 출력하는 코딩
		int size = names.length;
		names[names.length-1] = "홍길동";
		
		

	}  

}


