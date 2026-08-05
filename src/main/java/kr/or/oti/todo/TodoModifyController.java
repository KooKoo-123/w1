package kr.or.oti.todo;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class TodoModifyController
 */
@WebServlet("/todo/modify")
public class TodoModifyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//tid에 대한 할일 상세 정보를 얻는다 
		
		//할일 상세 정보 출력 
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/todo/modify.jsp");
		rd.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//tid에 대한 상세 정보를 수정한다  
		
		
		//목록으로 이동한다 
		response.sendRedirect("/todo/list");
	}

}
