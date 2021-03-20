import java.util.Scanner;

public class Test {

    private final static String QUIT = "QUIT";
    private final static String ADDPERSON = "np";
    private final static String ADDDISH = "nd";
    private final static String CHANGEDISH = "udd";
    private final static String FINDDISH = "gd";
    private final static String PRINTMENU = "pm";

    public static void main(String[] args) throws InterruptedException {
        Scanner in = new Scanner(System.in);
        boolean over = false;
        String op;// 储存单行
        while (!over) {
            op = in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数

            switch (command[0]) {
            case ADDPERSON:
                if (command.length != 4) {// 检查参数个数
                    System.out.println("Arguments illegal");
                } else {
                    Person tmp_person = Person.addPerson(command[1], command[2], command[3]);// 如果不合法会在Person类里报错
                    if (tmp_person != null) {// 如果合法
                        System.out.println(tmp_person.toString());
                    }
                }
                break;

            case ADDDISH:
                
                break;
            case CHANGEDISH:

            case FINDDISH:

            case PRINTMENU:

            case QUIT:
                System.out.println("----- Good Bye! -----");
                over = true;
                break;
            default:
                System.out.println("Command not exists");
                break;
            }
            // if (command[0].equals(add)) {
            // if (command.length != 4) {// 检查参数个数
            // System.out.println("Arguments illegal");
            // } else {
            // Person tmp_person = Person.addPerson(command[1], command[2], command[3]);//
            // 如果不合法会在Person类里报错
            // if (tmp_person != null) {// 如果合法
            // System.out.println(tmp_person.toString());
            // }
            // }

            // } else if (command[0].equals(quit)) {// 输入退出指令
            // System.out.println("----- Good Bye! -----");
            // break;
            // }
        }
        System.exit(0);
    }
}
