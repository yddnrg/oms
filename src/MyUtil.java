import java.util.HashMap;
import java.util.regex.Pattern;

public class MyUtil
{
    // 指令
    public final static String QUIT = "QUIT";
    public final static String ADD_PERSON = "np";
    public final static String ADD_DISH = "nd";
    public final static String CHANGE_DISH = "udd";
    public final static String FIND_DISH = "gd";
    public final static String PRINT_MENU = "pm";

    //选项
    public final static String BY_ID = "-id";
    public final static String BY_KEY = "-key";

    // 检查选项个数以及选项格式
    public static HashMap<String, Integer[]> command_len = new HashMap<String, Integer[]>();
    // 输出
    public final static String PERSON_ERROR_COUNT = "Arguments illegal";
    public final static String ERROR_COUNT = "Params' count illegal";
    public final static String ERROR_FORM = "Input illegal";
    public final static String BYE = "----- Good Bye! -----";
    public final static String NO_COMMAND = "Command not exists";
    public final static String HAVE_DISH = "Dish exists";
    public final static String NO_DISH = "Dish does not exist";
    public final static String CHANG_DISH_ERROR = "Change dish illegal";

    public static boolean checkCommand(String[] command)
    {
        for (Integer len : command_len.get(command[0]))
        {
            if (command.length == len)
            {
                return true;
            }
        }
        System.out.println(ERROR_COUNT);
        return false;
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

}
