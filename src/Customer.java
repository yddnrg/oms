import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;

public class Customer extends Person {
    private boolean isVIP = false; // 是否是会员
    private double balance; // 余额
    private int orderCount = 0; // 订单编号
    Order nowOrder = null; // 当前未confirm订单
    private List<Order> orderList = new ArrayList<Order>();

    public boolean getVIP() {
        return this.isVIP;
    }

    public void setVIP(boolean isVIP) {
        this.isVIP = isVIP;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public static boolean checkRechargeMoney(String moneyStr) {
        double money = 0;
        if (MyUtil.checkNoNegativeDouble(moneyStr)) {
            money = Double.parseDouble(moneyStr);
            if (money < 100 || money >= 1000) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public void recharge(String moneyStr) {
        if (!checkRechargeMoney(moneyStr)) {
            System.out.println("Recharge input illegal");
        } else {
            this.balance += Double.parseDouble(moneyStr);
        }
    }

    public void toVip() {
        if (balance >= 200) {
            this.isVIP = true;
            System.out.println("Apply VIP success");
        } else {
            System.out.println("Please recharge more");
        }
    }

    @Override
    public String toString() {
        return String.format("PID:%s,Name:%s,Sex:%c,Phone:%s,PWD:%s", PID, name, sex, phoneNum, PWD);
    }

    @Override
    public boolean checkThisPID(String str) {
        // TODO Auto-generated method stub
        String regex = "(Cu)\\d{5}";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    @Override
    public void thisAct() {
        // TODO Auto-generated method stub
        boolean over = false;
        Menu menu = Menu.getInstance();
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
                case "rc":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        this.recharge(command[1]);
                    }
                    break;
                case "gb":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        System.out.println("Balance: " + this.getBalance());
                    }
                    break;
                case "aplVIP":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        this.toVip();
                    }
                    break;
                case "gd":
                    if (MyUtil.checkMainCommand(command, 1)) {
                        if (command[1].equals("-id")) {
                            menu.searchDishByID(command[2]);
                        } else if (command[1].equals("-key")) {
                            if (command.length == 3) {
                                menu.searchDishByKey(command[2]);
                            } else if (command.length == 5) {
                                menu.searchDishByKey(command[2], command[3], command[4]);
                            }
                        }
                    }
                    break;
                case "pm":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        if (command.length == 1) {
                            menu.printAll();
                        } else if (command.length == 3) {
                            menu.printAll(command[1], command[2]);
                        }
                    }
                    break;
                case "order":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        this.orderCommand();
                    }
                    break;
                case "co":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        this.checkOrder();
                    }
                    break;
                case "confirm":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        confirmOrder();
                    }
                    break;
                // 不是该人员特殊act，判断是否是通用act
                default:
                    Person.personAct(command, this);
                    break;
            }
        }
    }

    public void orderCommand() {
        boolean over = false;
        this.nowOrder = getUnconfirmedOrder(this.orderList);
        String op;// 储存单行
        while (!over) {
            op = MyUtil.in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数
            switch (command[0]) {
                case "add":
                    if (MyUtil.checkMainCommand(command, 1)) {
                        addOrder(nowOrder, command[1], command[2], Integer.parseInt(command[3]));
                    }
                    break;
                case "finish":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        if (!nowOrder.getDishList().isEmpty()) {
                            orderList.add(nowOrder);
                            over = true;
                        } else {
                            System.out.println("Please select at least one dish to your order");
                            continue;
                        }
                    }
                    break;
                default:
                    System.out.println(MyUtil.NO_COMMAND);
                    break;
            }
        }
    }

    public Order getUnconfirmedOrder(List<Order> orderList) {
        for (Order order : orderList) {
            if (!order.getConfirmed()) {
                return order;
            }
        }
        return new Order(this.getPID(), this.PID + "_" + (++this.orderCount));
    }

    public void addOrder(Order order, String option, String key, int m) {
        Dish dish = null;
        if (option.equals("-i")) {
            dish = Menu.getInstance().getDishByID(key);
        }
        if (option.equals("-n")) {
            dish = Menu.getInstance().getDishByName(key);
        }
        if (dish != null) {
            if (dish.getTot() == 0) {
                System.out.println("Dish selected is sold out");
            } else if (dish.getTot() < m) {
                System.out.println("Dish is out of stock");
            } else {

                for (Dish existDish : nowOrder.getDishList()) {
                    if (existDish.getDID().equals(dish.getDID())) {
                        existDish.setTot(existDish.getTot() + m);
                        dish.setTot(dish.getTot() - m);
                        return;
                    }
                }

                Dish dishClone = null;
                try {
                    dishClone = (Dish) dish.clone();
                    dishClone.setTot(m);
                } catch (CloneNotSupportedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                dish.setTot(dish.getTot() - m);
                order.getDishList().add(dishClone);
            }
        } else {
            System.out.println("Dish selected not exist");
        }
    }

    public void checkOrder() {

        if (nowOrder == null) {
            System.out.println("No order");
        } else {
            List<Dish> dishList = nowOrder.getDishList();
            double totPrice = 0;
            if (dishList.isEmpty()) {
                System.out.println("No order");
            } else {
                Comparator cmp = new DishComparator();
                Collections.sort(dishList, cmp);
                int i = 0;
                for (Dish dish : dishList) {
                    System.out.println(++i + "." + dish.toStringForCustomer());
                    totPrice += dish.getTot() * dish.getPrice();
                }
                System.out.println("|");
                System.out.println("SUM:" + String.format("%.1f", totPrice));
            }
        }
    }

    public void confirmOrder() {
        if (nowOrder == null) {
            System.out.println("No order can be confirmed");
        } else {
            // 交给符合条件的waiter
            Waiter waiter = PersonList.getInstance().getWaiter();
            waiter.getOrderList().add(nowOrder);
            nowOrder.setWaiterId(waiter.getPID());
            nowOrder.setConfirmed(true);
            OrderMap.getInstance().getOrderMap().put(nowOrder.getOrderId(), nowOrder);
            nowOrder = null;
            System.out.println("Order Confirmed");
        }
    }

}
