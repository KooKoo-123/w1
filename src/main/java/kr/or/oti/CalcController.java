package kr.or.oti;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CalcController
 */
@WebServlet("/calc/calcResult")
public class CalcController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String numStr1 = request.getParameter("num1");
		String numStr2 = request.getParameter("num2");
		int num1 = 0;
		int num2 = 0;

		if (numStr1 != null && !numStr1.isEmpty()) {
			try {
				num1 = Integer.parseInt(numStr1);
			} catch (Exception e) {
			}
		}

		if (numStr2 != null && !numStr2.isEmpty()) {
			try {
				num2 = Integer.parseInt(numStr2);
			} catch (Exception e) {
			}
		}

		int result = num1 + num2;

		//자바코드영역에서 jsp 영역으로 변수를 전달하는 방법  
		request.setAttribute("result", result);
		
//		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/calcView/calcResult.jsp");
//		rd.forward(request, response);
		
		response.sendRedirect("/index");
	}

}
