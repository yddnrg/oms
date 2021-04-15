import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Customer extends Person {
    private boolean isVIP;
    private double balance;
    private boolean isDining;
    private List<Dish> orderList = new ArrayList<Dish>();
    private List<Dish> noServeList = new ArrayList<Dish>();

    @Override
    public String toString() {
        return String.format("PID:%s,Name:%s,Sex:%c,Phone:%s,PWD:%s", PID, name, sex, phoneNum, PWD);
    }
}
