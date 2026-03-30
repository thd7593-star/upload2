package com.example.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "MemberC", value = "/del") /*뒷주소 내 맘대로*/
public class MemberC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        // 삭제하는일시키기
        MemberDAO.delMember(M.getMember(request));
        // 어디로 넘길지 ?
//        MemberDAO.getALLMember(request);
//        request.getRequestDispatcher("member_list.jsp").forward(request, response);
//        System.out.println(11);
        response.sendRedirect("/all");
//        System.out.println(22);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

    }

    public void destroy() {
    }
}