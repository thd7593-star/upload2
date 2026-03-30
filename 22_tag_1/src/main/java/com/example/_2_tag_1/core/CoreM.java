package com.example._2_tag_1.core;



import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;

public class CoreM {
    public static void work(HttpServletRequest request) {

        //1. 값 받기

        int year = Integer.parseInt(request.getParameter("y"));
        System.out.println(year);

        int curYear = LocalDate.now().getYear();
        int age = curYear - year +1;
        request.setAttribute("age", age);
    }
}
