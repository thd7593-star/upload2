package format;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

public class FormatM {

    public static void dataMaker(HttpServletRequest request){
        int a = 123456789;
        double b = 0.4566;
        double c = 123123.456456;
        Date date = new Date();

        request.setAttribute("a", a);
        request.setAttribute("b", b);
        request.setAttribute("c", c);
        request.setAttribute("d", date);





    }
}
