import java.util.List;
import java.util.ArrayList;

public class Order {
    private String orderId;
    private String customerId;
    private String waiterId;
    private List<Dish> dishList = new ArrayList<Dish>();
    private boolean isConfirmed;
    private boolean isDelivered;

    public String getOrderId() {
        return orderId;
    }
    public Order(String CID, String ID) {
        this.customerId = CID;
        this.orderId = ID;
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

    public String toString(){
        StringBuffer ans=new StringBuffer("OID:"+this.orderId+",DISH:[");
        for (Dish dish : dishList) {
            ans.append(dish.getTot()+" "+dish.getName()+",");
        }
        ans.replace(ans.length()-1, ans.length(), "]");
        return ans.toString();
    }

}
