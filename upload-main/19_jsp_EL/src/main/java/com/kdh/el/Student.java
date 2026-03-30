package com.kdh.el;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@Data

public class Student {
    // 결과에서 뭐 쓸지

    private String name;
    private double mid;
    private double fin;
    private double avg;
    private String grade;

    public Student(String name, int mid, int fin, int avg, String grade) {
    }

    public Student() {

    }
}
