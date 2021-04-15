import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private boolean isVIP;
    private double balance;
    private boolean isDining;
    private List<Dish> orderList = new ArrayList<Dish>();
    private List<Dish> noServeList = new ArrayList<Dish>();

}
