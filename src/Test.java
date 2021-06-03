public class Test {

    public static void main(String[] args) {

        PersonList personList = PersonList.getInstance();

        boolean over = false;
        String op;// 储存单行

        // 初始化指令与数量选项对应关系
        MyUtil.init();

        while (!over) {
            op = MyUtil.in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数

            switch (command[0]) {
                case "SUDO":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        System.out.println(MyUtil.SUDO_IN);
                        SudoCommand.sudoCommand(personList);
                    }
                    break;

                case "login":
                    if (MyUtil.checkMainCommand(command, 1)) {
                        if (command[1].equals("-i")) {
                            personList.loginByID(command[2], command[3]);
                        } else if (command[1].equals("-n")) {
                            personList.loginByName(command[2], command[3]);
                        }
                    }
                    break;

                case "QUIT":
                    if (MyUtil.checkMainCommand(command, 0)) {
                        System.out.println(MyUtil.BYE);
                        System.exit(0);
                    }
                    break;

                default:
                    System.out.println(MyUtil.NO_COMMAND);
                    break;
            }
        }
    }
}
