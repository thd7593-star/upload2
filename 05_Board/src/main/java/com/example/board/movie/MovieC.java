package com.example.board.movie;

import com.example.board.account.AccountDAO;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "MovieC", value = "/movie")
public class MovieC extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AccountDAO.ADAO.loginCheck(request);

        if (request.getParameter("type") != null && request.getParameter("type").equals("d")) {
            MovieDAO.MDAO.deleteMovie(request);



            response.sendRedirect("movie");
        }else {

            MovieDAO.MDAO.selectAllMovie(request);


            request.setAttribute("content", "jsp/movie/movie.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        MovieDAO.MDAO.addMovie(request);


        response.sendRedirect("movie");
    }

    @Override
    public void destroy() {
    }
}
