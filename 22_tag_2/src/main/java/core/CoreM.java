package core;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.ArrayList;

public class CoreM {
    public static void work(HttpServletRequest request) {

        //1. 값 받기

        int year = Integer.parseInt(request.getParameter("y"));
        System.out.println(year);

        int curYear = LocalDate.now().getYear();
        int age = curYear - year +1;
        request.setAttribute("age", age);



        int[] ar = {1,2,3,4,5};
        request.setAttribute("ar", ar); /*실어서 보내려고 하는것*/

        ArrayList<Menu> menus = new ArrayList<>(); /*메뉴들을 배열에 담는것*/
        menus.add(new Menu("레스고세트", 5500));
        menus.add(new Menu("정상수세트", 1500));
        menus.add(new Menu("야지세트", 4500));
        menus.add(new Menu("소맥세트", 8500));
        menus.add(new Menu("김선민세트", 7500));
        request.setAttribute("menus", menus);

    }
}
