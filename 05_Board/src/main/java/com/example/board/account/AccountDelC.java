package com.example.board.account;

import com.example.board.main.DBManeger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet(name = "AccountDelC", value = "/user-delete")
public class AccountDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        AccountDAO.delUser(request);

        response.sendRedirect("hello-servlet");
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        if (AccountDAO.ADAO.delUser(request)) {
            //삭제가 성공시
            response.sendRedirect("hello-servlet");
        } else
        {
            // 아닐때는
            response.sendRedirect("user-info");
        }


    }

    public void destroy() {
    }
}
