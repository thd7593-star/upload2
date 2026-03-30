package com.example.board.movie;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data

public class MovieDTO { //무비 JSP의   ${movie.title}쪽 참고
    //결과페이지에서 뭐쓸지 생각 , DB보고써라
    //데이터를 담아서 이동시키는 객체

    private int no;
    private String title;
    private String actor;
    private String img;
    private String story;

}


