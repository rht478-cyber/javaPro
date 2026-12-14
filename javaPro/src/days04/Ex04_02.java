package days04;

/**
 * @author kenik
 * @date 2026. 11. 26. 오후 12:08:39
 * @subject 
 * @content
 */
public class Ex04_02 {

   /**
    * @param args
    */
   public static void main(String[] args) {
      
	   char a = 'x';
	   
	   // 8) 문자 a가 알파벳이다.
	   // 대문자 또는 소문자
	   // ('A' <= a && a <= 'Z') || ('a' <= a && a <= 'z')
	      
	   // 7)문자 a가 소문자이다.
	   // 'a' <= && a <= 'z'   
      
	   // 6) 문자 a가 대문자이다.
	   // a == 'A' || a=='B'|| a=='C' .. || a=='Z'
	   // a == 65 || a== 66|| a== 67 .. || a== 92
	   // 'A'<+ a && a <= 'Z'
	   
      // 3 + 5 + 2
    //  System.out.println('0'<=a<='9');
	  //  System.out.println('0' <= a && a <= '9');  출력 결과: false
      
      
      // ----------------------------------------------
      // 5) a 문자가 숫자 체크 수식
      // a == '0' || a == '1' || a=='2' .. || a=='9'
      // a == 48 || a == 49 || a==50 .. || a==57
      // 48 <= a <= 57
      // '0' <= a <= '9'
      
      // 'A'  65   0100 0001
      // 'B'  66
      //
      // 'a'  97
      // 'b'  98
      
      // '0' ??
      // '1' ??
      // '9' ??
      // Alt + Shift + A
      System.out.printf("'%c'(%d)\n", '0', (int)'0');
      System.out.printf("'%c'(%d)\n", '1', (int)'1');
      System.out.printf("'%c'(%d)\n", '2', (int)'2');
      System.out.printf("'%c'(%d)\n", '3', (int)'3');
      System.out.printf("'%c'(%d)\n", '4', (int)'4');
      System.out.printf("'%c'(%d)\n", '5', (int)'5');
      System.out.printf("'%c'(%d)\n", '6', (int)'6');
      System.out.printf("'%c'(%d)\n", '7', (int)'7');
      System.out.printf("'%c'(%d)\n", '8', (int)'8');
      System.out.printf("'%c'(%d)\n", '9', (int)'9');
      

   }

}



