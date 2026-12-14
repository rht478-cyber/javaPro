package days09;






public class Ex04 {
	public static void main(String[] args)  {
		
		// 1차원 배열 : 열
		// int [] m = new int[8];
		
		// 2차원 배열 : 2행 4열
		// int [][] m = new int[2][4];
		
		// 3차원 배열 : 2면 2행 2열
		// int [][][] m = new int[2][2][2];
		
		
		// 1/2/3학년 10반에 30명 학생의 국어 점수 저장 배열 선언 : 1차원 배열
		// int [] kors = new int[900];
		
		//문제) 3학년 5반 17번 학생의 국어 점수 ? kors[626]
		//문제) 2학년 3반 국어 평균 ? kors[260]~kors[289]
		
		// 3면 10행 30열 3차원 배열 선언
		// 학년  반  번
		int [][][] kors = new int[3][10][30];
		//문제) 3학년 5반 17번 학생의 국어 점수 ? kors[2][4][16]
		//문제) 2학년 3반 국어 평균 ? kors[1][2][0]~kors[1][2][29]
		
		
	}
}
