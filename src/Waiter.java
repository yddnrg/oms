import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

public class Waiter extends Person {
    private List<Order> orderList = new LinkedList<Order>();

    public List<Order> getOrderList() {
        return orderList;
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

                    }
                    break;
                case "rw":
                    if (MyUtil.checkMainCommand(command, 0)) {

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
            for (Order order : orderList) {
                System.out.println(order.toString());
            }
        }
    }

    public void manageOrder() {
        if (orderList.isEmpty()) {
            System.out.println("No serving order");
        } else {
            Order order = orderList.get(0);
            Kitchen.getInstance().getOrderList().add(order);
            orderList.remove(0);
            System.out.println("Manage order success");
        }
    }
}
