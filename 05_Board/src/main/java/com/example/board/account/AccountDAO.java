package com.example.board.account;

import com.example.board.main.DBManeger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {


    public static final AccountDAO ADAO = new AccountDAO(); //싱글톤패턴


    private AccountDAO(){

    } //싱글톤 완성 !!



    public  boolean loginCheck(HttpServletRequest request) {

        AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        if (user != null) {
            request.setAttribute("loginPage", "jsp/account/loginOK.jsp");
            return true;

        } else {
            request.setAttribute("loginPage", "jsp/account/login.jsp");
            return false;
        }

    }

    public  void login(HttpServletRequest request) {

        String id = request.getParameter("id");
        String pw = request.getParameter("pw");
        if (id == null) {
            id = (String) request.getParameter("iddd");

        }

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from login_test where l_id=?";

        try {
            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, id);

            String msg = null;

            rs = pstmt.executeQuery();

            if (rs.next()) {
                if (rs.getString("l_pw").equals(pw)) {
                    System.out.println("로그인성공");
                    msg = "로그인성공";

                    AccountVO vo = new AccountVO();
                    vo.setId(rs.getString("l_id"));
                    vo.setPw(rs.getString("l_pw"));
                    vo.setName(rs.getString("l_name"));

                    //request.setAttribute("user", vo);
                    HttpSession hs = request.getSession();
                    hs.setAttribute("user", vo);
                    hs.setMaxInactiveInterval(5 * 60);


                } else {
                    System.out.println("비번 에러");
                    msg = "비번에러";
                }
            } else {
                System.out.println("유저 없음");
                msg = "유저 없음";
            }

            request.setAttribute("msg", msg);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, rs);
        }
    }

    public static void logout(HttpServletRequest request) {
        HttpSession session = request.getSession();
//            session.invalidate(); //세션을 초기화하는 코드임 3가지방법 첫번째방법은 비추임!!
//            session.removeAttribute("user");
        session.setAttribute("user", null);
    }

    public static boolean delUser(HttpServletRequest request) {
        //1. 값 or db
        AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "delete login_test where l_id=?";
        try {
            if (user.getPw().equals(request.getParameter("pw"))) {
                con = DBManeger.connect();
                pstmt = con.prepareStatement(sql);
                pstmt.setString(1, user.getId());

                if (pstmt.executeUpdate() == 1) {
                    System.out.println("delete success");
                    logout(request);
                    return true;
                }

            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }

        return false;
    }

    public  void editUser(HttpServletRequest request) {

        //1. 값 or db
        AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "update login_test set l_pw=?, l_name=? where l_id=?";
        try {

            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);

            String name = request.getParameter("name");
            String pw = request.getParameter("pw");

            pstmt.setString(1, pw);
            pstmt.setString(2, name);
            pstmt.setString(3, user.getId());


            if (pstmt.executeUpdate() == 1) {
                System.out.println("edit update success");
                request.setAttribute("iddd", user.getId());

                //로그인 다시
                //login(request);

                //세션 업데이트하기
                user.setName(name);
                user.setPw(pw);



            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }


    }

}

