import java.util.ArrayList;
import java.util.List;

public class PersonList {
    private List<Person> personList = new ArrayList<Person>();

    public void sudoCommand() {
        boolean over = false;
        String op;// 储存单行

        while (!over) {
            op = MyUtil.in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数
            switch (command[0]) {
            
            case "SQ":
                over = true;
                
                break;
            default:
            }

        }
    }
}
