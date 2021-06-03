import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

public class Cook extends Person {
    @Override
    public String toString() {
        return String.format("PID:%s,Name:%s,Sex:%c,Phone:%s,PWD:%s", PID, name, sex, phoneNum, PWD);
    }

    @Override
    public boolean checkThisPID(String str) {
        // TODO Auto-generated method stub
        String regex = "(Co)\\d{5}";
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
                case "cook":
                    if (MyUtil.checkMainCommand(command, 0) && !Kitchen.getInstance().getOrderList().isEmpty()) {
                        // 按送达顺序取菜（队列）
                        Order order = Kitchen.getInstance().getOrderList().get(0);
                        System.out.println("Finish order:" + order.getOrderId());
                        Kitchen.getInstance().getOverOrderList().add(order);
                        Kitchen.getInstance().getOrderList().remove(0);

                    }
                    break;

                // 不是该人员特殊act，判断是否是通用act
                default:
                    Person.personAct(command, this);
                    break;
            }
        }
    }
}
