package in.kce;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		//HttpSession session = request.getSession();
		//String user=(String)session.getAttribute("user");
		Cookie[] c=request.getCookies();
		String user =c[0].getValue();
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.print("<html><body><b>Welcome to Customer page</b><br>");
		out.print(user);
		out.print("</body></html>");
		out.close();
	}
}