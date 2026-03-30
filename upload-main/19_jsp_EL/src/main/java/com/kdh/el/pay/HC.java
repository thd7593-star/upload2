package com.kdh.el.pay;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/pay")
public class HC extends HttpServlet {
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
               request.getRequestDispatcher("pay/input.html").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	          Model.calc(request);
	          request.getRequestDispatcher("pay/output.jsp").forward(request, response);
	}
/*POST로 뺄거면 INPUT HTML에도 POST가 있어야함!! */
}
