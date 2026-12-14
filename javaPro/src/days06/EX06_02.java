package days06;

import java.util.Scanner;

/**
 * @author oc
 * @date 2026. 11. 30. 오후 4:05:44
 * @subject 가위 바위 보 게임 구현...
 * @content  1  2   3
       ( Rock Paper Scissores)
       
 */  

public class EX06_02 {

	
	public static void main(String[] args) {
	
		int computer = 2;
		int user = 3;
		
		String [] rpsArr = new String[3];
		rpsArr[0] = "가위";
		rpsArr[1] = "바위";
		rpsArr[2] = "보";
				
		System.out.println("컴퓨터:"+rpsArr[computer-1]);
		System.out.println("사용자:"+rpsArr[-1]);
		
		
		

	}  

}


