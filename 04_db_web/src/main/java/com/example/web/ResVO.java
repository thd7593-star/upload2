package com.example.web;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResVO {
    // 결과에서 뭐 쓸지? OR DB보고 써라
    private int no;
    private String name;
    private String place;
    private String img;

}
