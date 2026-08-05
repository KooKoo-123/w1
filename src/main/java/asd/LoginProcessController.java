package asd;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/member/loginProcess")
public class LoginProcessController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 한글 깨짐 방지
		request.setCharacterEncoding("UTF-8");
		
		// 사용자가 입력한 파라미터 값 받기
		String id = request.getParameter("loginId");
		String pw = request.getParameter("loginPw");
		
		String message = "";
		
		// 임시 로그인 검증 로직 (아이디: admin, 비밀번호: 1234 일 때 성공)
		if("kosa".equals(id) && "kosa1004".equals(pw)) {
		    message = id + "님, 환영합니다! 로그인 성공!";
		} else {
		    message = "아이디 또는 비밀번호가 올바르지 않습니다.";
		}
		
		// 결과를 request에 담아서 View로 전달
		request.setAttribute("message", message);
		
		// 결과 화면 View로 포워드
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/loginView/loginResult.jsp");
		rd.forward(request, response);
	}
}