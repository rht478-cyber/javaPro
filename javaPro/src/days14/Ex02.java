package days14;



/**
 * @author oc
 * @date 2026. 12. 10. 오전 11:20:38
 * @subject  final 메서드
 * @content	 final 클래스
 */

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent p = new Parent();
		

	} // main

} // class

class Parent extends Object{
	// 걷다 메서드 
	// public final void walking() {
	public void walking() {
		System.out.println("> 천천히 걷기");
	}
}
// 최종 클래스에 final 붙인다.
// final class Child extends Parent {
class Child extends Parent {	
	// Cannot override the final method from Parent
	@Override
	public void walking() {
		System.out.println("> 조금 빠르게 걷기");
	}
	
}
// The type GrandChild cannot subclass the final class Child
//class GrandChild extends Child {
	
