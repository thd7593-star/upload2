package com.example.board.movie;

import com.example.board.main.DBManeger;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieDAO {

    public static final MovieDAO MDAO = new MovieDAO();

    private MovieDAO() {
    }

    private ArrayList<MovieDTO> movies;

    // 전체조회
    public void selectAllMovie(HttpServletRequest request){
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from movie_test";

        try{
            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            MovieDTO dto = null;
            movies = new ArrayList<>();

            while (rs.next()){
                dto = new MovieDTO();
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_title"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
                movies.add(dto);
            }

            request.setAttribute("movies", movies);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, rs);
        }
    }

    // 추가
    public void addMovie(HttpServletRequest req) {
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "insert into movie_test values(movie_test_seq.nextval,?,?,?,?)";
        String path = "C:\\kd\\dbws_intellij\\upload\\movieFile";

        try{
            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);

            MultipartRequest mr = new MultipartRequest(
                    req,
                    path,
                    1024 * 1024 * 20,
                    "UTF-8",
                    new DefaultFileRenamePolicy()
            );

            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String fileName = mr.getFilesystemName("file");

            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
            System.out.println(fileName);

            story = story.replaceAll("\r\n", "<br>");

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, fileName);
            pstmt.setString(4, story);

            if (pstmt.executeUpdate() == 1){
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }
    }

    // 삭제
    public void deleteMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "delete from movie_test where m_no = ?";

        try{
            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, request.getParameter("no"));

            if (pstmt.executeUpdate() == 1){
                System.out.println("delete success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }
    }

    // 상세조회
    public void getMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from movie_test where m_no = ?";

        try{
            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, request.getParameter("no"));

            rs = pstmt.executeQuery();

            MovieDTO dto = null;

            if (rs.next()){
                dto = new MovieDTO();
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_title"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
            }

            request.setAttribute("movie", dto);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, rs); // 수정됨
        }
    }

    // 수정 (이미지 변경 없음)
    public void upMovie(HttpServletRequest req) {
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "update movie_test set m_title=?, m_actor=?, m_story=? where m_no = ?";

        try{
            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);

            String title = req.getParameter("title");
            String actor = req.getParameter("actor");
            String story = req.getParameter("story");
            String no = req.getParameter("no");

            story = story.replaceAll("\r\n", "<br>");

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, story);
            pstmt.setString(4, no);

            if (pstmt.executeUpdate() == 1){
                System.out.println("update success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }
    }

    // 수정 (이미지 포함)
    public void upMovie2(HttpServletRequest req) {
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "update movie_test set m_title=?, m_actor=?, m_story=?, m_img=? where m_no = ?";
        String path = "C:\\dbws_intellij\\05_Board\\build\\libs\\exploded\\board-1.0-SNAPSHOT.war\\movieFile";

        try{
            con = DBManeger.connect();
            pstmt = con.prepareStatement(sql);

            MultipartRequest mr = new MultipartRequest(
                    req,
                    path,
                    1024 * 1024 * 20,
                    "UTF-8",
                    new DefaultFileRenamePolicy()
            );

            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String newImg = mr.getFilesystemName("newImg");
            String no = mr.getParameter("no");
            String oldImg = mr.getParameter("oldImg");

            String img = (newImg == null) ? oldImg : newImg;

            story = story.replaceAll("\r\n", "<br>");

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, story);
            pstmt.setString(4, img);
            pstmt.setString(5, no);

            req.setAttribute("noo", no);

            if (pstmt.executeUpdate() == 1){
                System.out.println("edit success");

                if (newImg != null){
                    File f = new File(path + "/" + oldImg);
                    f.delete();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManeger.close(con, pstmt, null);
        }
    }

    // 페이징
    public void paging(int pageNum, HttpServletRequest req) {
        if (movies == null) return; // 추가

        req.setAttribute("currentPage", pageNum);

        int total = movies.size();
        int cnt = 3;

        int totalPage = (int)Math.ceil((double) total / cnt);
        req.setAttribute("totalPage", totalPage);

        int start = total - (cnt * (pageNum - 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<MovieDTO> items = new ArrayList<>();

        for (int i = start - 1 ; i > end; i--) {
            items.add(movies.get(i));
        }

        req.setAttribute("movies", items);
    }


}