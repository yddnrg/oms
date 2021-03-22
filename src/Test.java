import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Test
{
    // 指令
    private final static String QUIT = "QUIT";
    private final static String ADDPERSON = "np";
    private final static String ADDDISH = "nd";
    private final static String CHANGEDISH = "udd";
    private final static String FINDDISH = "gd";
    private final static String PRINTMENU = "pm";
    // 输出
    private static HashMap<String, Integer> CommandLen = new HashMap<String, Integer>();
    private static HashMap<String, String[]> CommandOption = new HashMap<String, String[]>();

    // 输出
    private final static String ERRORCOUNT = "Params' count illegal";
    private final static String ERROEFORM = "Input illegal";

    private static boolean checkCommand(String[] command)
    {
        if (command.length != CommandLen.get(command[0]))
        {
            System.out.println(ERRORCOUNT);
            return false;
        }
        return true;
    }

    private static boolean checkCommand(String[] command, int option)
    {
        if (command.length != CommandLen.get(command[0]))
        {
            System.out.println(ERRORCOUNT);
            return false;
        }
        else
        {
            for (String string : CommandOption.get(command[0]))
            {
                if (command[option].equals(string))
                {
                    return true;
                }
            }
            System.out.println(ERROEFORM);
            return false;
        }
    }

    public static boolean checkInt(String str)
    {
        String regex = "^(-)?\\d+";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    public static boolean checkDouble(String str)
    {
        String regex = "^(-?\\d+)(\\.\\d+)?";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    public static void main(String[] args) throws InterruptedException
    {
        Scanner in = new Scanner(System.in);
        Menu menu = new Menu();
        boolean over = false;
        String op;// 储存单行

        CommandLen.put("nd", 5);
        CommandLen.put("udd", 4);
        CommandLen.put("gd", 3);
        CommandLen.put("pm", 1);

        CommandOption.put("gd", new String[]{"-id", "-key"});
        CommandOption.put("udd", new String[]{"-n", "-t", "-p"});

        while (!over)
        {
            op = in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数

            switch (command[0])
            {
                case ADDPERSON:
                    if (command.length != 4)
                    {// 检查参数个数
                        System.out.println("Arguments illegal");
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

                case ADDDISH:
                    if (checkCommand(command))
                    {
                        if (checkDouble(command[3]) && checkInt(command[4]))
                        {
                            menu.addDish(command[1], command[2], command[3], command[4]);
                        }
                        else
                        {
                            System.out.println(ERROEFORM);
                        }

                    }
                    break;

                case CHANGEDISH:
                    if (checkCommand(command, 2))
                    {
                        if ((command[2].equals("-n")) || (command[2].equals("-t") && checkInt(command[3])) || (command[2].equals("-p") && checkDouble(command[3])))
                        {
                            menu.changeDish(command[2], command[1], command[3]);
                        }
                        else
                        {
                            System.out.println(ERROEFORM);
                        }

                    }
                    break;

                case FINDDISH:
                    if (checkCommand(command, 1))
                    {
                        if (command[1].equals("-id"))
                        {
                            menu.searchDishByID(command[2]);
                        }
                        else if (command[1].equals("-key"))
                        {
                            menu.searchDishByKey(command[2]);
                        }
                    }
                    break;

                case PRINTMENU:
                    if (checkCommand(command))
                    {
                        menu.printAll();
                    }
                    break;

                case QUIT:
                    System.out.println("----- Good Bye! -----");
                    over = true;
                    break;

                default:
                    System.out.println("Command not exists");
                    break;
            }
        }
        System.exit(0);
    }
}
