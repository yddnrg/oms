import java.util.LinkedList;
import java.util.List;

public class Kitchen {
    private static Kitchen instance;

    private Kitchen() {
    }

    public static Kitchen getInstance() {
        if (instance == null)
            instance = new Kitchen();
        return instance;
    }

    private List<Order> orderList = new LinkedList<Order>();
    private List<Order> overOrderList = new LinkedList<Order>();

    public List<Order> getOrderList() {
        return orderList;
    }

    public List<Order> getOverOrderList() {
        return overOrderList;
    }
}
