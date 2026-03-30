package com.example.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = " ResDelC", value = "/del")
public class ResDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //삭제하는일

        ResM.delRes(request);
        //어디로?
        response.sendRedirect("show");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {



    }

    public void destroy() {
    }
}