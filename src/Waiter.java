import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class Waiter extends Person {
    private List<Order> orderList = new LinkedList<Order>();
    private List<Order> overOrderList = new LinkedList<Order>();
    private Map<String, Order> orderMap = OrderMap.getInstance().getOrderMap();
    private Kitchen kitchen = Kitchen.getInstance();

    public List<Order> getOrderList() {
        return orderList;
    }

    public List<Order> getOverOrderList() {
        return overOrderList;
    }

    @Override
    public String toString() {
        return String.format("PID:%s,Name:%s,Sex:%c,Phone:%s,PWD:%s", PID, name, sex, phoneNum, PWD);
    }

    @Override
    public boolean checkThisPID(String str) {
        // TODO Auto-generated method stub
        String regex = "(Wa)\\d{5}";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    @Override
    public void thisAct() {
        // TODO Auto-generated method stub
        boolean over = false;
        String op;// 储存单行
        while (!over) {
            op = MyUtil.in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数
            switch (command[0]) {
                case "back":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        System.out.println(MyUtil.LOGIN_LOGOUT);
                        over = true;
                    }
                    break;
                case "gl":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        printOrderList();
                    }
                    break;
                case "mo":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        manageOrder();
                    }
                    break;
                case "sr":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        ServicePay(command[1]);
                    }
                    break;
                case "rw":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        ServiceRecharge(command[1], command[2]);
                    }
                    break;
                default:
                    Person.personAct(command, this);
                    break;
            }
        }
    }

    public void printOrderList() {
        if (orderList.isEmpty()) {
            System.out.println("No serving order");
        } else {
            int i = 0;
            for (Order order : orderList) {
                System.out.println(++i + ". " + order.toStringForPrint());
            }
        }
    }

    public void manageOrder() {
        if (orderList.isEmpty()) {
            System.out.println("No serving order");
        } else {
            Order order = orderList.get(0);
            kitchen.getOrderList().add(order);
            order.setDelivered(true);
            overOrderList.add(order);
            orderList.remove(0);
            System.out.println("Manage order success");
        }
    }

    private boolean ServiceCheck(String OID) {
        Order order = orderMap.get(OID);
        if (order == null || (!orderList.contains(order) && !overOrderList.contains(order))) {
            System.out.println("Order serve illegal");
            return false;
        } else if (!kitchen.getOverOrderList().contains(order)) {
            System.out.println("Order not cooked");
            return false;
        } else if (order.getPaid()) {
            System.out.println("Order already checkout");
            return false;
        } else {
            return true;
        }
    }

    public void ServicePay(String OID) {
        if (ServiceCheck(OID)) {
            Order order = orderMap.get(OID);
            double totPrice = 0;
            Customer customer = (Customer) PersonList.getInstance().getPersonMap().get(order.getCustomerId());
            for (Dish dish : order.getDishList()) {
                totPrice += dish.getTot() * dish.getPrice();
            }
            if (customer.getVIP()) {
                totPrice *= 0.8;
            }

            if (customer.getBalance() < totPrice) {
                System.out.println("Insufficient balance");
            } else {
                customer.setBalance(customer.getBalance() - totPrice);
                System.out.println(order.toStringForPay() + ",TOTAL:" + String.format("%.1f", totPrice) + ",BALANCE:"
                        + String.format("%.1f", customer.getBalance()));
                if(customer.getBalance()<200){
                    customer.setVIP(false);
                }
                overOrderList.remove(order);
            }
        }
    }

    public void ServiceRecharge(String CID, String money) {
        Customer customer = (Customer) PersonList.getInstance().getPersonMap().get(CID);
        if (customer != null) {
            customer.recharge(money);
            if (customer.getBalance() >= 200) {
                customer.setVIP(true);
            }
        }

    }
}
