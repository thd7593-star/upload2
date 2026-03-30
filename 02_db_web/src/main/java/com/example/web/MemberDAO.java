package com.example.web;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static void getALLMember(HttpServletRequest request) {

        //1. 값 받기 또는 db세팅

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from member_test";

        try {
            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            int no, age;
            String name;
            MemberDTO memberDTO = null;
            ArrayList<MemberDTO> members = new ArrayList<>();

            while (rs.next()) {
                no = rs.getInt(1);
                name = rs.getString(2);
                age = rs.getInt(3);
                memberDTO = new MemberDTO(no, name, age); //오버로딩생성자객체만든고
                members.add(memberDTO);
            }
            System.out.println(members);
            request.setAttribute("members", members);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, rs);
        }

    }

    public static void addMember(HttpServletRequest request) {
        //1. 값 or DB
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into member_test values (member_test_seq.nextval, ?, ?)";

        try {
            request.setCharacterEncoding("UTF-8");
            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);

            String name = request.getParameter("n");
            String age = request.getParameter("a");
            pstmt.setString(1, name);
            pstmt.setString(2, age);

            pstmt.executeUpdate();


            if (pstmt.executeUpdate() == 1) {
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, null);
        }


    }

    public static void delMember(HttpServletRequest request) {
        //1. 값받기 or
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "delete from member_test where m_no =?";

        try {

            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);

            String no = request.getParameter("num");
            pstmt.setString(1, no);


            if (pstmt.executeUpdate() == 1) {
                System.out.println("delete success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, null);
        }
    }

    public static void updateMemverName(HttpServletRequest request) {
        //1. 값 or db

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "update member_test set m_name=? where m_no=?";

        try {

            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);

            String no = request.getParameter("num");
            String name = request.getParameter("name");

            pstmt.setString(1, name);
            pstmt.setString(2, no);


            if (pstmt.executeUpdate() == 1) {
                System.out.println("name update success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, null);
        }
    }

}

