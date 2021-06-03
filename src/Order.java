import java.util.List;
import java.util.ArrayList;

public class Order {
    private String orderId;
    private String customerId;
    private String waiterId;
    private List<Dish> dishList = new ArrayList<Dish>();
    private boolean isConfirmed = false;
    private boolean isDelivered = false;
    private boolean isPaid = false;

    public Order(String CID, String ID) {
        this.customerId = CID;
        this.orderId = ID;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setDelivered(boolean isDelivered) {
        this.isDelivered = isDelivered;
    }

    public boolean getDelivered() {
        return this.isDelivered;
    }

    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }

    public boolean getPaid() {
        return this.isPaid;
    }

    public void setWaiterId(String waiterId) {
        this.waiterId = waiterId;
    }

    public String getWaiterId() {
        return waiterId;
    }

    public void setConfirmed(boolean isConfirmed) {
        this.isConfirmed = isConfirmed;
    }

    public boolean getConfirmed() {
        return this.isConfirmed;
    }

    public List<Dish> getDishList() {
        return dishList;
    }

    public String toStringForPrint() {
        StringBuffer ans = new StringBuffer("OID:" + this.orderId + ",DISH:[");
        for (Dish dish : dishList) {
            ans.append(dish.getTot() + " " + dish.getName() + ",");
        }
        ans.replace(ans.length() - 1, ans.length(), "]");
        return ans.toString();
    }

    public String toStringForPay() {
        StringBuffer ans = new StringBuffer("OID:" + this.orderId + ",DISH:[");
        for (Dish dish : dishList) {
            ans.append(dish.getName() + " " + String.format("%.1f", dish.getPrice() * dish.getTot()) + ",");
        }
        ans.replace(ans.length() - 1, ans.length(), "]");
        return ans.toString();
    }
}
