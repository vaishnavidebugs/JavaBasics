package Calendar;

import java.util.Calendar;

public class Cal {
    static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        System.out.println(c.get(Calendar.DAY_OF_MONTH));
        System.out.println(c.get(Calendar.WEEK_OF_YEAR));
    }
}
