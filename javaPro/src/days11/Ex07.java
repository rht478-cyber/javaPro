package days11;

import java.io.IOException;


public class Ex07 {

	public static void main(String[] args) throws IOException {
		

		Person p1 = new Person();
		
		
		p1.setName("홍길동");
		
		p1.setAge(-20);
		System.out.println( p1.getAge() );
		
		p1.setGender(true);
		System.out.println(p1.isGender());
		
		p1.setGender(true);
		System.out.println(p1.isGender());
		
	}

}
