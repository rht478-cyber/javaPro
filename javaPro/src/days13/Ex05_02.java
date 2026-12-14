package days13;

/**
 * @author kenik
 * @date 2026. 12. 9. 오후 2:20:58
 * @subject 
 * @content
 */
public class Ex05_02 {

	public static void main(String[] args) {
		Document doc1 = new Document();
		Document doc2 = new Document();
		Document doc3 = new Document();
		Document doc4 = new Document("자바문서.txt");
		Document doc5 = new Document();
		
	} // main

} // class

// 문서 클래스
class Document{
	
	static int count = 1;   // 문서번호  필드 
	String fileName; // 문서 이름 필드
	
	// 디폴트 생성자
	Document(){
		this( String.format("Noname%d.txt", count) );  // this 2 용도: 생성자에서 다른 생성자를 호출할 때의 this
		count++;
	}
	// 생성자 1
	Document(String fileName){
		// this 1 용도: 멤버를 가리킬 때의 this
		this.fileName = fileName;
		System.out.printf("문서 \"%s\"가 생성되었습니다.\n", this.fileName);
	}
	
}










