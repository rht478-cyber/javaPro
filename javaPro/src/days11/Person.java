package days11;


// 사람


public class Person {

	// 필드
	private String name = null;
	private int age = 0;
	private boolean gender = false;

	// getter, setter
	public String getName( ) {
		return name;
	}
	public void setName(String n) {
		name = n;
	}



	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if (0<age && age <=120) {
			this.age = age;
		} else {
			System.out.println();
		}

	}
	public boolean isGender() {
		return gender;
	}
	public void setGender(boolean gender) {
		this.gender = gender;
	}
	// 메서드
	public void dispPerson() {
		System.out.printf("> 이름:%s, 나이%d, 성별%b \n", name, age, gender);

	}


}
