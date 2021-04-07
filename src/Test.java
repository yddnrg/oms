import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Menu menu = new Menu();
        boolean over = false;
        String op;// 储存单行

        MyUtil.command_len.put("np", new Integer[] { 4 });
        MyUtil.command_len.put("QUIT", new Integer[] { 1 });
        MyUtil.command_len.put("nd", new Integer[] { 5 });
        MyUtil.command_len.put("udd", new Integer[] { 4 });
        MyUtil.command_len.put("gd", new Integer[] { 3, 5 });
        MyUtil.command_len.put("pm", new Integer[] { 1, 3 });
        MyUtil.command_len.put("QUIT", new Integer[] { 1 });

        MyUtil.command_option.put("gd", new String[] { "-id", "-key" });
        MyUtil.command_option.put("udd", new String[] { "-n", "-t", "-p" });

        while (!over) {
            op = in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数

            switch (command[0]) {
            case MyUtil.ADD_PERSON:
                if (MyUtil.checkCommandLen(command)) {
                    Person tmp_person = Person.addPerson(command[1], command[2], command[3]);// 如果不合法会在Person类里报错
                    if (tmp_person != null) {// 如果合法
                        System.out.println(tmp_person.toString());
                    }
                }
                break;

            case MyUtil.ADD_DISH:
                if (MyUtil.checkCommandLen(command)) {
                    menu.addDish(command[1], command[2], command[3], command[4]);
                }
                break;

            case MyUtil.CHANGE_DISH:
                if (MyUtil.checkCommandOption(command, 1) && MyUtil.checkCommandLen(command)) {
                    menu.changeDish(command[1], command[2], command[3]);
                }
                break;

            case MyUtil.FIND_DISH:
                if (MyUtil.checkCommandOption(command, 1) && MyUtil.checkCommandLen(command)) {
                    if (command[1].equals(MyUtil.BY_ID)) {
                        menu.searchDishByID(command[2]);
                    } else if (command[1].equals(MyUtil.BY_KEY)) {
                        if (command.length == 3) {
                            menu.searchDishByKey(command[2]);
                        } else if (command.length == 5) {
                            menu.searchDishByKey(command[2], command[3], command[4]);
                        }
                    }
                }
                break;

            case MyUtil.PRINT_MENU:
                if (MyUtil.checkCommandLen(command)) {
                    if (command.length == 1) {
                        menu.printAll();
                    } else if (command.length == 3) {
                        menu.printAll(command[1], command[2]);
                    }
                }
                break;

            case MyUtil.QUIT:
                if (MyUtil.checkCommandLen(command)) {
                    System.out.println(MyUtil.BYE);
                    over = true;
                }

                break;

            default:
                System.out.println(MyUtil.NO_COMMAND);
                break;
            }
        }
        System.exit(0);
    }
}
