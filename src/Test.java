import java.util.Scanner;

public class Test
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Menu menu = new Menu();
        boolean over = false;
        String op;// 储存单行

        MyUtil.command_len.put("nd", new Integer[]{5});
        MyUtil.command_len.put("udd", new Integer[]{4});
        MyUtil.command_len.put("gd", new Integer[]{3});
        MyUtil.command_len.put("pm", new Integer[]{1});

        MyUtil.command_option.put("gd", new String[]{"-id","-key"});
        MyUtil.command_option.put("udd", new String[]{"-n","-t","-p"});

        while (!over)
        {
            op = in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数

            switch (command[0])
            {
                case MyUtil.ADD_PERSON:
                    if (command.length != 4)
                    {// 检查参数个数
                        System.out.println(MyUtil.PERSON_ERROR_COUNT);
                    }
                    else
                    {
                        Person tmp_person = Person.addPerson(command[1], command[2], command[3]);// 如果不合法会在Person类里报错
                        if (tmp_person != null)
                        {// 如果合法
                            System.out.println(tmp_person.toString());
                        }
                    }
                    break;

                case MyUtil.ADD_DISH:
                    if (MyUtil.checkCommandLen(command))
                    {
                        if (MyUtil.checkDouble(command[3]) && MyUtil.checkInt(command[4]))
                        {
                            menu.addDish(command[1], command[2], command[3], command[4]);
                        }
                        else
                        {
                            System.out.println(MyUtil.ERROR_FORM);
                        }

                    }
                    break;

                case MyUtil.CHANGE_DISH:
                    if (MyUtil.checkCommandOption(command, 2) && MyUtil.checkCommandLen(command))
                    {
                        if (((command[2].equals("-n")) || (command[2].equals("-t") && MyUtil.checkInt(command[3]))
                                || (command[2].equals("-p") && MyUtil.checkDouble(command[3]))))
                        {
                            menu.changeDish(command[2], command[1], command[3]);
                        }
                        else
                        {
                            System.out.println(MyUtil.ERROR_FORM);
                        }

                    }
                    break;

                case MyUtil.FIND_DISH:
                    if (MyUtil.checkCommandOption(command, 1) && MyUtil.checkCommandLen(command))
                    {
                        if (command[1].equals(MyUtil.BY_ID))
                        {
                            menu.searchDishByID(command[2]);
                        }
                        else if (command[1].equals(MyUtil.BY_KEY))
                        {
                            if (command.length == 3)
                            {
                                menu.searchDishByKey(command[2]);
                            }
                            else if (MyUtil.checkInt(command[3]) && MyUtil.checkInt(command[4]))
                            {
                                menu.searchDishByKey(command[2], Integer.parseInt(command[3]),
                                        Integer.parseInt(command[4]));
                            }
                            else
                            {
                                System.out.println(MyUtil.ERROR_FORM);
                            }

                        }
                        else
                        {
                            System.out.println(MyUtil.ERROR_FORM);
                        }
                    }
                    break;

                case MyUtil.PRINT_MENU:
                    if (MyUtil.checkCommandLen(command))
                    {
                        if (command.length == 1)
                        {
                            menu.printAll();
                        }
                        else if (MyUtil.checkInt(command[1]) && MyUtil.checkInt(command[2]))
                        {
                            menu.printAll(Integer.parseInt(command[1]), Integer.parseInt(command[2]));

                        }
                        else
                        {
                            System.out.println(MyUtil.ERROR_FORM);
                        }

                    }
                    break;

                case MyUtil.QUIT:
                    System.out.println(MyUtil.BYE);
                    over = true;
                    break;

                default:
                    System.out.println(MyUtil.NO_COMMAND);
                    break;
            }
        }
        System.exit(0);
    }
}
