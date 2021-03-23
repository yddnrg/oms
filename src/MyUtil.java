import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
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
    public final static String EMPTY = "Empty Menu";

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

    public static boolean containKey(String str, String key)
    {
        StringBuffer tmp = new StringBuffer();
        for (int i = 0; i + key.length() <= str.length(); i++)
        {
            tmp.append(str.substring(i, i + key.length()));
            if (tmp.toString().compareToIgnoreCase(key) == 0)
            {
                return true;
            }

            tmp.setLength(0);
        }
        return false;
    }

    public static void printForDish(List<Dish> dishList, boolean all)
    {
        if (dishList.isEmpty())
        {
            System.out.println(all ? MyUtil.EMPTY : MyUtil.NO_DISH);
        }
        else
        {
            Comparator cmp = new DishComparator();
            Collections.sort(dishList, cmp);
            for (int i = 0; i < dishList.size(); i++)
            {
                System.out.println((i + 1) + ". " + dishList.get(i).toString());
            }
        }

    }

    public static List<Dish> getListByKey(HashMap<String, Dish> idmenu, String key)
    {
        List<Dish> found = new ArrayList<Dish>();
        for (String DishID : idmenu.keySet())
        {
            if (MyUtil.containKey(idmenu.get(DishID).getName(), key))
            {
                found.add(idmenu.get(DishID));
            }
        }
        return found;
    }


}

class DishComparator implements Comparator<Dish>
{
    @Override
    public int compare(Dish dish1, Dish dish2)
    {
        if (dish1.getDID().charAt(0) == 'H' && (dish2.getDID().charAt(0) == 'C' || dish2.getDID().charAt(0) == 'O'))
        {
            return -1;
        }
        else if (dish1.getDID().charAt(0) == 'C' && dish2.getDID().charAt(0) == 'O')
        {
            return -1;
        }
        else if (dish1.getDID().charAt(0) == dish2.getDID().charAt(0))
        {
            return dish1.getDID().compareTo(dish2.getDID()) > 0 ? 1 : -1;
        }
        else
        {
            return 1;
        }
    }
}
