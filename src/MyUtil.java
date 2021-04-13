import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class MyUtil {
    // 指令
    public static final String QUIT = "QUIT";
    public static final String ADD_PERSON = "np";
    public static final String ADD_DISH = "nd";
    public static final String CHANGE_DISH = "udd";
    public static final String FIND_DISH = "gd";
    public static final String PRINT_MENU = "pm";

    // 选项
    public static final String BY_ID = "-id";
    public static final String BY_KEY = "-key";

    // 指令对应的选项个数map以及指令对应的选项格式map
    public static HashMap<String, Integer[]> command_len = new HashMap<String, Integer[]>();
    public static HashMap<String, String[]> command_option = new HashMap<String, String[]>();

    // 输出
    public static final String ERROR_COUNT = "Params' count illegal";
    public static final String ERROR_FORM = "Input illegal";
    public static final String BYE = "----- Good Bye! -----";
    public static final String NO_COMMAND = "Command not exist";
    public static final String HAVE_DISH = "Dish exists";
    public static final String NO_DISH = "Dish does not exist";
    public static final String CHANG_DISH_ERROR = "Change dish illegal";
    public static final String EMPTY = "Empty Menu";
    public static final String ERROR_ID = "Did input illegal";
    public static final String ERROR_PAGE = "Page slice method's params input illegal";
    public static final String INNER_QUIT = "Exit page check mode";
    public static final String INNER_NO_COMMAND = "Call inner method illegal";
    public static final String INNER_PAGE_EMPTY = "Menu is empty, exit page check mode";
    public static final String INNER_FIRST_PAGE = "This is the first page";
    public static final String INNER_LAST_PAGE = "This is the last page";
    public static final String INNER_HELP = "n-next page,l-last page,f-first page,q-quit";

    // 通用scanner
    public static Scanner in = new Scanner(System.in);

    // 输入当前行，判断参数数量是否合理，合理则返回true否则返回false
    public static boolean checkCommandLen(String[] command) {
        for (Integer len : command_len.get(command[0])) {
            if (command.length == len) {
                return true;
            }
        }
        System.out.println(ERROR_COUNT);
        return false;
    }

    // 输入当前行和该指令的选项位置，判断选项格式是否合理，合理则返回true否则返回false
    public static boolean checkCommandOption(String[] command, int place) {
        if (command.length > place) {
            for (String op : command_option.get(command[0])) {
                if (command[place].equals(op)) {
                    return true;
                }
            }
        }

        System.out.println(NO_COMMAND);
        return false;
    }

    // 检查字符串是否为int
    public static boolean checkInt(String str) {
        String regex = "^-?\\d+";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    // 检查字符串是否为非负整数
    public static boolean checkNoNegativeInt(String str) {
        String regex = "^\\d+";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    // 检查字符串是否为非负浮点数
    public static boolean checkNoNegativeDouble(String str) {
        String regex = "^\\d+(\\.\\d+)?";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    // 检查字符串str是否包含key字串，不区分大小写
    public static boolean containKey(String str, String key) {
        StringBuffer tmp = new StringBuffer();
        for (int i = 0; i + key.length() <= str.length(); i++) {
            tmp.append(str.substring(i, i + key.length()));
            if (tmp.toString().compareToIgnoreCase(key) == 0) {
                return true;
            }

            tmp.setLength(0);
        }
        return false;
    }

    // 输入已排序的DishList及输出范围，进行输出
    public static void printComparedDishList(List<Dish> dishList, int left, int right) {
        for (int i = left; i < right; i++) {
            System.out.println((i + 1) + ". " + dishList.get(i).toString());
        }
    }

    // 输入DishList，当前页码，最终页剩余菜品个数，总页数，每页菜品个数。按页码进行输出
    public static void printPageDishList(List<Dish> dishList, int now_page, int last_page, int tot_page, int page_num) {
        int left = (now_page - 1) * page_num;
        int right = left + (now_page == tot_page ? last_page : page_num);

        System.out.println("Page: " + now_page);
        for (int i = left; i < right; i++) {
            System.out.println((i - left + 1) + ". " + dishList.get(i).toString());
        }
        System.out.println(MyUtil.INNER_HELP);
    }

    // 在map中寻找菜名包括key的dish，返回所有包含key的Dish的List
    public static List<Dish> getListByKey(HashMap<String, Dish> idmenu, String key) {
        List<Dish> found = new ArrayList<Dish>();
        for (String DishID : idmenu.keySet()) {
            if (MyUtil.containKey(idmenu.get(DishID).getName(), key)) {
                found.add(idmenu.get(DishID));
            }
        }
        return found;
    }

    // 判断新菜品名字是否重复
    public static boolean checkRepeatName(HashMap<String, Dish> idmenu, String name) {
        for (String id : idmenu.keySet()) {
            if (idmenu.get(id).getName().equals(name)) {
                return false;
            }
        }
        return true;
    }

}
