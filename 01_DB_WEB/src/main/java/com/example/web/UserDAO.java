package com.example.web;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class UserDAO {

    public static void showAllPeople(HttpServletRequest request) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "select * from name_age_test";

        try {
            con = DBManeger.connect();
            System.out.println("connect success");

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            ArrayList<Human> humans = new ArrayList<>();
            Human human = null;

            while (rs.next()) {
                human = new Human(rs.getString("n_name"), rs.getInt("n_age"));
                humans.add(human);
            }

            System.out.println(humans);
            request.setAttribute("humans", humans);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, ps, rs); // 순서만 수정
        }
    }

    // 👇 여기 안에 넣고, 오타 + {}만 추가
    public static void addPeople(HttpServletRequest request) {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            String name = request.getParameter("n");
            String age = request.getParameter("a");


            con = DBManeger.connect();
            System.out.println("연결성공 ");
            ps = con.prepareStatement("insert into name_age_test values(?,?)");
            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(age));

            if (ps.executeUpdate() == 1) {
                System.out.println("insert success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, ps, null);
        }
    }
}