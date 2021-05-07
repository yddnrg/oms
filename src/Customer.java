import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Customer extends Person {
    private boolean isVIP;
    private double balance;
    private boolean isDining;
    private List<Dish> orderList = new ArrayList<Dish>();
    private List<Dish> noServeList = new ArrayList<Dish>();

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
                    break;
                case "checkOrder":
                    break;
                case "confirm":
                    break;
                case "checkLeft":
                    break;
                case "checkOut":
                    break;
                default:
                    Person.personAct(command, this);
                    break;
            }
        }
    }
}
