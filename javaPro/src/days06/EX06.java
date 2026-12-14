package days06;

import java.util.Scanner;

/**
 * @author oc
 * @date 2026. 11. 30. 오후 4:05:44
 * @subject 가위 바위 보 게임 구현...
 * @content  1  2   3
       ( Rock Paper Scissores)
       
 */  

public class EX06 {

	public static void main(String[] args) {
	
		String [] rpsArr = new String[3];
		rpsArr[0] = "가위";
		rpsArr[1] = "바위";
		rpsArr[2] = "보";
		
		Scanner scanner = new Scanner(System.in);
		
		int computer, user;
		
		computer = (int)(Math.random() * 3) + 1;
		
		System.out.print("> 사용자 가위(1)/바위(2)/보(3) 선택: ");
		user = scanner.nextInt();
		
//		System.out.printf("컴퓨터:%d, 사용자: %d\n", computer, user);
		System.out.printf("컴퓨터:%s, 사용자: %s\n", rpsArr [computer-1], rpsArr [user-1]);
		
		switch ( computer - user ) {
		case 0:
			System.out.println("무승부");
			break;

		case 1:
			System.out.println("컴퓨터 승리");
			break;
		case -2:
			System.out.println("컴퓨터 승리");
			break;
		case -1:
			System.out.println("사용자 승리");
			break;
		case 2:
			System.out.println("사용자 승리");
			break;
		
		}
		
		
		
		

	}  

}


