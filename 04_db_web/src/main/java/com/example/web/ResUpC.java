package com.example.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = " ResUpC", value = "/up")
public class ResUpC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //수정하는일
        ResM.upResName(request);
        //어디로?
        response.sendRedirect("show"); //그대로 쇼화면에서 보여주고싶으니까!
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {



    }

    public void destroy() {
    }
}