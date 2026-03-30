package com.example.web;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {

    // 전체 조회
    public static ArrayList<MemberDTO> getALLMember() {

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

                memberDTO = new MemberDTO(no, name, age);
                members.add(memberDTO);
            }

            System.out.println(members);
            return members;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, rs);
        }

        return null;
    }

    // 추가
    public static void addMember(MemberDTO member) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into member_test values (member_test_seq.nextval, ?, ?)";

        try {
            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);

            String name = member.getName();
            int age = member.getAge();

            pstmt.setString(1, name);
            pstmt.setInt(2, age);

            if (pstmt.executeUpdate() == 1) {
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, null);
        }
    }

    // 삭제
    public static void delMember(MemberDTO member) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "delete from member_test where m_no = ?";

        try {
            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);

            int no = member.getNo();
            pstmt.setInt(1, no);

            if (pstmt.executeUpdate() == 1) {
                System.out.println("delete success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(conn, pstmt, null);
        }
    }

    // 이름 수정
    public static void updateMemberName(MemberDTO member) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "update member_test set m_name = ? where m_no = ?";

        try {
            conn = DBManeger.connect();
            pstmt = conn.prepareStatement(sql);

            String name = member.getName();

            int no = member.getNo();

            pstmt.setString(1, name);
            pstmt.setInt(2, no);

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