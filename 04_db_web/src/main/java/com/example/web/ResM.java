package com.example.web;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResM {

    public static void addRes(HttpServletRequest request) { //추가하는거
        // 값 받기 or DB
        String savePath = request.getSession().getServletContext().getRealPath("upload");
        System.out.println(savePath);
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            MultipartRequest mr = new MultipartRequest(request, savePath,
                    1024102420, "utf-8", new DefaultFileRenamePolicy()); // 24mg까지 업로드 가능

            String name = mr.getParameter("name");
            String place = mr.getParameter("place");
            String img = mr.getFilesystemName("img");


            String sql = "insert into restaurant_test values(restaurant_test_seq.nextval,?,?,?)";

            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, name);
            pstmt.setString(2, place);
            pstmt.setString(3, img);
            if (pstmt.executeUpdate() == 1) {
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }


    }

    public static void showAllRes(HttpServletRequest request) { //다 보여주는거
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBManeger.connect();
            String sql = "select * from restaurant_test";

            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();
            ResVO resVO = null;
            ArrayList<ResVO> restaurants = new ArrayList<>(); // 전체 조회는 배열이 필수 다 봐야 하기 때문

            while (rs.next()) {
                resVO = new ResVO();
                resVO.setNo(rs.getInt("r_no"));
                resVO.setName(rs.getString("r_name"));
                resVO.setPlace(rs.getString("r_place"));
                resVO.setImg(rs.getString("r_img"));

                restaurants.add(resVO);
            }
            request.setAttribute("restaurants", restaurants); // 이래야 jsp에서 출력이 가능

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }


    }

    public static void delRes(HttpServletRequest request) { //딜리트
        Connection con = null;
        PreparedStatement pstmt = null;


        try {
            con = DBManeger.connect();
            String sql = "delete from restaurant_test where r_no=?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1,request.getParameter("no"));

            if(pstmt.executeUpdate() == 1){
                System.out.println("delete success");
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }


    }

    public static void upResName(HttpServletRequest request) { //업데이트
        Connection con = null;
        PreparedStatement pstmt = null;


        try {
            con = DBManeger.connect();
            String sql = "update restaurant_test set r_name=? where r_no=?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1,request.getParameter("n"));
            pstmt.setString(2,request.getParameter("pk"));

            if(pstmt.executeUpdate() == 1){
                System.out.println("update success");
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }


    }
    }
