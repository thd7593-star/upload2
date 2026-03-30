package format;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Snack {

    private int no;
    private String name;
    private double price;
    private Date date;


    public static void snacks(HttpServletRequest request){

        Snack s = new Snack(1, "감자깡", 1000, new Date());
        Snack w = new Snack(2, "꽃게랑", 2000, new Date());
        Snack f = new Snack(3, "고래밥", 3000, new Date());

        ArrayList<Snack> snacks = new ArrayList<>();

        snacks.add(s);
        snacks.add(w);
        snacks.add(f);

        request.setAttribute("snacks", snacks);
    }
}