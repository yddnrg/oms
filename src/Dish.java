import java.util.regex.Pattern;

public class Dish {
    private String name;
    private String DID;
    private double price;
    private int tot;

    public void setDID(String dID) {
        DID = dID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setTot(int tot) {
        this.tot = tot;
    }

    public String getDID() {
        return DID;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getTot() {
        return tot;
    }

    public static boolean checkID(String id) {
        String regex="[HCO]\\d{6}";
        Pattern pattern=Pattern.compile(regex);
        return pattern.matcher(id).matches();
    }

    public static boolean checkDishName(String name) {
        return false;
        
    }
    public static boolean checkPrice(String price) {
        return false;
        
    }
    public static boolean checkTot(String tot) {
        return false;
        
    }
    public String toString() {
        return String.format("DID:%s,DISH:%s,PRICE:%lf,TOTAL:%d", this.DID, this.name, this.price, this.tot);
    }
}
