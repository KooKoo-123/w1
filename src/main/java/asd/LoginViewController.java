package asd;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/member/loginForm")
public class LoginViewController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 보안이 적용된 WEB-INF 안의 login.jsp로 포워드(이동)
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/loginView/login.jsp");
		rd.forward(request, response);
	}
}