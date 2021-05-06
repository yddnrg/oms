import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Waiter extends Person {
    private List<Customer> customerList = new ArrayList<Customer>();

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
                default:
                    Person.personAct(command, this);
                    break;
            }
        }
    }
}
