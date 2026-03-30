package com.example.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all") /*뒷주소 내 맘대로*/
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //전체 조회하는 일을 하자
        request.setAttribute(
                "members", MemberDAO.getALLMember());

        //어디로 갈래?
        request.getRequestDispatcher("member_list.jsp").forward(request, response);

    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //등록하는일
        MemberDAO.addMember(M.getMember(request));

        //어디로?
        //MemberDAO.getALLMember(request);
        // request.getRequestDispatcher("member_list.jsp").forward(request, response);

        response.sendRedirect("all");
    }

    public void destroy() {
    }
}