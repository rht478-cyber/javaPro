package days13;

/**
 * @author kenik
 * @date 2026. 12. 9. 오전 11:38:24
 * @subject 
 * @content  [싱글톤(Singleton) 패턴]
 *           - 프로그램 전체에서 객체를 단 하나만 생성하도록 보장하는 디자인 패턴
 *           - 데이터베이스 연결 관리 객체:  Data Access Object
 *             예) 게시판처리하는 DB 연결객체: BoardDAO
 *             
 *           - 설정(Configuration) 객체
 *           - 로그(Logger) 객체
 *           - 스레드 풀( Thread Pool ) 객체
 */
public class Ex04 {

	public static void main(String[] args) {
		
		// The constructor BoardDAO() is not visible
		// BoardDAO dao = new BoardDAO();
		BoardDAO dao = BoardDAO.getInstance();
		System.out.println( dao.hashCode() );
		
		dao.create();
		dao.delete();
		dao.update();
		dao.read();
		
		dao.create();
		dao.create();
		
		
		BoardDAO dao2 = BoardDAO.getInstance();
		System.out.println( dao2.hashCode() );
		dao2.create();
		dao2.update();
		
		BoardDAO dao3 = BoardDAO.getInstance();
		System.out.println( dao3.hashCode() );

	}

}
