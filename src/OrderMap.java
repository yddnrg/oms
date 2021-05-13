import java.util.HashMap;
import java.util.Map;

public class OrderMap {
    private static OrderMap instance;

    private OrderMap() {
    }

    public static OrderMap getInstance() {
        if (instance == null)
            instance = new OrderMap();
        return instance;
    }

    private Map<String, Order> orderMap = new HashMap<String, Order>();

    public Map<String, Order> getOrderMap() {
        return orderMap;
    }
}
