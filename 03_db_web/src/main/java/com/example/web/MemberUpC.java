package com.example.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "MemberUpC", value = "/update")
public class MemberUpC extends HttpServlet {

    // GET (삭제)
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        //수정하는일
        MemberDAO.updateMemberName(M.getMember(request));

        //어디로?
        response.sendRedirect("all");

    }


    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {


    }

    public void destroy() {
    }
}