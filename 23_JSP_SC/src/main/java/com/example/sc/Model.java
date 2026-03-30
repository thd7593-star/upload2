package com.example.sc;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Model {


    /*
     *
     *
     * 1. parameter - V에서 만든값 ( HTML, JSP, GET요청 만든 문자열 , FORM > INPUT NAME_
     *-          -   String, String[] -chkbox
     *               req에 실려서 전송
     *
     * - 값 읽을때
     * -java : req.getParameter("이름")
     * -EL : ${param.이름}
     *---------------------------------------------------
     * 2. attr - 자바에서 만든 값
     *      -Object 다 된다!
     *       -req에 실려서 전송
     *
     * - 값 읽을때
     * -java : req.getParameter("이름")
     * -EL : ${이름}
     *
     *
     * */

    public static void printSC(HttpServletRequest request) {
        /*/session.attr - java(M,C) - 서버~~~~클라이언트 연결상태에 담김 (둘이 연결이 끊기면 사라지니까)
         * ㄴ 이거의 형은 OBJECT , 시간제한이있음! (안만지면 기본 30분)
         *
         * / 값 읽을때
         * JAVA: req.getSession().getAttribute("이름")
         * EL : ${이름} / ${sessionScope.이름}
         *
         * */


        Object session = request.getSession().getAttribute("c");
        System.out.println(session);


        /*
         * cookie - java에서만든것
         * -값 읽을때
         * EL : ${cookie.쿠키이름.value}
         */

        Cookie[] cookies = request.getCookies();
        for (Cookie cookie : cookies) {
            System.out.println(cookie.getName());
            if (cookie.getName().equals("d")) {
                System.out.println(cookie.getValue());
            }
        }

    }

    public static void make(HttpServletRequest request, HttpServletResponse response) {
        String bbb = "zzz";
        request.setAttribute("b", bbb);

        request.getParameter("a");

        //    param, attr
        // 특성 third에서 사용할수가없음!!
        //session, cookie

        String ccc = "세션~~~";
        HttpSession hs = request.getSession();
        hs.setAttribute("c", ccc);
        hs.setMaxInactiveInterval(10);//10초를 의미함


        //1. session
        //서버와 클라이언트 연결상태 ( 접속한거)
        //연결만 살아있으면 이 사이트 어디에서든 사용이 가능하다

        //연결이 끊어지면 못 씀 (서버와 접속 종료, 브라우저를 닫았을떄)
        //세션 유지시간 (기본30분)

        //유지시간 이내에 '요청'등이 일어나지 않으면 죽음 .
        //시간내에'요청'등 작업을 하면 갱신됨 ( 유지시간 초기화)

        //2.cookie

        //사용자 컴퓨터에 파일로 저장
        //브라우저를 꺼도 , 접속을 끊어도, 재부팅을해도 살아있음

        //시간제한 걸 수 있음.

        String ddd = "쿠키~~";
        Cookie coo = new Cookie("d", ddd);
        coo.setMaxAge(5 * 60); //5분이라는 뜻임 ! 60초 곱하기 5분?
        response.addCookie(coo);


    }
}