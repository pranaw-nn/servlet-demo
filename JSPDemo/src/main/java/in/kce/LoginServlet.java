package in.kce;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	String user = request.getParameter("userName");
	String pass = request.getParameter("password");
	if(user.equalsIgnoreCase("administrator@kce.ac.in")) {
			RequestDispatcher rd = request.getRequestDispatcher("AdminServlet");
			rd.forward(request, response);
		}
		else {
			//HttpSession session = request.getSession();
			String userdata[] = user.split("@");
			Cookie c = new Cookie("user", userdata[0]);
			response.addCookie(c);
			
			//session.setAttribute("user", userdata[0]);
			RequestDispatcher rd = request.getRequestDispatcher("UserServlet");
			rd.forward(request, response);
		}
	}
}
