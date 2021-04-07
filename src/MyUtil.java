import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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

    // 检查选项个数以及选项格式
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

    public static boolean checkCommandLen(String[] command) {
        for (Integer len : command_len.get(command[0])) {
            if (command.length == len) {
                return true;
            }
        }
        System.out.println(ERROR_COUNT);
        return false;
    }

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

    public static boolean checkPositiveInt(String str) {
        String regex = "^\\d+";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

    public static boolean checkPositiveDouble(String str) {
        String regex = "^\\d+(\\.\\d+)?";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(str).matches();
    }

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

    public static void printForDish(List<Dish> dishList, boolean all) {
        if (dishList.isEmpty()) {
            System.out.println(all ? MyUtil.EMPTY : MyUtil.NO_DISH);
        } else {
            Comparator cmp = new DishComparator();
            Collections.sort(dishList, cmp);
            for (int i = 0; i < dishList.size(); i++) {
                System.out.println((i + 1) + ". " + dishList.get(i).toString());
            }
        }

    }

    public static void printForDishByPage(List<Dish> dishList, boolean all, int n, int m) {
        int totPage = 0, lastPage = 0;
        if (dishList.isEmpty()) {
            System.out.println(all ? MyUtil.INNER_PAGE_EMPTY : MyUtil.NO_DISH);
            return;
        } else {
            Comparator cmp = new DishComparator();
            Collections.sort(dishList, cmp);
            totPage = dishList.size() / m;
            lastPage = dishList.size() % m;
        }
        Scanner in = new Scanner(System.in);
        boolean over = false;
        String op;// 储存单行

        while (!over) {
            op = in.nextLine();
            String[] command = op.split("\\s+");// 将一行字符串分割为指令+多个参数
            switch (command[0]) {
            case "n":
                break;
            case "l":
                break;
            case "f":
                break;
            case "q":
                System.out.println(MyUtil.INNER_QUIT);
                over = true;
                break;
            default:
                System.out.println(MyUtil.INNER_NO_COMMAND);
                break;
            }
        }
        System.exit(0);
    }

    public static List<Dish> getListByKey(HashMap<String, Dish> idmenu, String key) {
        List<Dish> found = new ArrayList<Dish>();
        for (String DishID : idmenu.keySet()) {
            if (MyUtil.containKey(idmenu.get(DishID).getName(), key)) {
                found.add(idmenu.get(DishID));
            }
        }
        return found;
    }

    public static boolean checkRepeatName(HashMap<String, Dish> idmenu, String name) {
        for (String id : idmenu.keySet()) {
            if (idmenu.get(id).getName().equals(name)) {
                return false;
            }
        }
        return true;
    }

}

class DishComparator implements Comparator<Dish> {
    @Override
    public int compare(Dish dish1, Dish dish2) {
        if (dish1.getDID().charAt(0) == 'H' && (dish2.getDID().charAt(0) == 'C' || dish2.getDID().charAt(0) == 'O')) {
            return -1;
        } else if (dish1.getDID().charAt(0) == 'C' && dish2.getDID().charAt(0) == 'O') {
            return -1;
        } else if (dish1.getDID().charAt(0) == dish2.getDID().charAt(0)) {
            return dish1.getDID().compareTo(dish2.getDID()) > 0 ? 1 : -1;
        } else {
            return 1;
        }
    }
}
