import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Menu {

    private HashMap<String, Dish> idmenu = new HashMap<String, Dish>();

    Menu() {

    }

    public void addDish(String DID, String name, String price, String tot) {
        if (!Dish.checkID(DID)) {
            System.out.println(MyUtil.ERROR_ID);
        } else if (idmenu.containsKey(DID)) {
            System.out.println(MyUtil.HAVE_DISH);
        } else {
            Dish dish = Dish.newDish(DID, name, price, tot);
            if (dish == null) {
                System.out.println("New dish's attributes input illegal");
            } else if (!MyUtil.checkRepeatName(idmenu, name)) {
                System.out.println("Name repeated");
            } else {
                idmenu.put(DID, dish);
                System.out.println("Add dish success");
            }
        }
    }

    public void changeDish(String option, String id, String str) {

        Dish dish = new Dish();
        if (!Dish.checkID(id)) {
            System.out.println(MyUtil.ERROR_ID);
            dish = null;
        } else if (!idmenu.containsKey(id)) {
            System.out.println(MyUtil.NO_DISH);
            dish = null;
        } else {
            dish = idmenu.get(id);
        }

        if (dish != null) {
            switch (option) {
            case "-n":
                if (!Dish.checkName(str)) {
                    System.out.println("New name input illegal");
                } else if (!MyUtil.checkRepeatName(idmenu, str)) {
                    System.out.println("New name repeated");
                } else {
                    dish.setName(str);
                    System.out.println("Update dish's name success");
                }
                break;
            case "-t":
                if (!Dish.checkTot(str)) {
                    System.out.println("Change dish's total illegal");
                } else {
                    dish.setTot(Integer.parseInt(str));
                    System.out.println("Update dish's total success");
                }
                break;
            case "-p":
                if (!Dish.checkPrice(str)) {
                    System.out.println("Change dish's price illegal");
                } else {
                    dish.setPrice(Double.parseDouble(str));
                    System.out.println("Update dish's price success");
                }
                break;
            default:
                break;
            }
        }
    }

    public Dish searchDishByID(String ID) {
        if (!Dish.checkID(ID)) {
            System.out.println("Did input illegal");
            return null;
        } else if (!idmenu.containsKey(ID)) {
            System.out.println(MyUtil.NO_DISH);
            return null;
        } else {
            System.out.println(idmenu.get(ID).toString());
            return idmenu.get(ID);
        }
    }

    public List<Dish> searchDishByKey(String key) {
        List<Dish> found = MyUtil.getListByKey(idmenu, key);
        MyUtil.printForDish(found, false);
        return found;
    }

    public List<Dish> searchDishByKey(String key, String n, String m) {
        if (!MyUtil.checkPositiveInt(n) || !MyUtil.checkPositiveInt(m)) {
            System.out.println(MyUtil.ERROR_PAGE);
            return null;
        } else {
            List<Dish> found = MyUtil.getListByKey(idmenu, key);
            MyUtil.printForDishByPage(found, false, Integer.parseInt(n), Integer.parseInt(m));
            return found;
        }
    }

    public void printAll() {
        List<Dish> all = new ArrayList<Dish>();
        for (String DishID : idmenu.keySet()) {
            all.add(idmenu.get(DishID));
        }
        MyUtil.printForDish(all, true);

    }

    public void printAll(String n, String m) {
        if (!MyUtil.checkPositiveInt(n) || !MyUtil.checkPositiveInt(m)) {
            System.out.println(MyUtil.ERROR_PAGE);
            return;
        } else {
            List<Dish> all = new ArrayList<Dish>();
            for (String DishID : idmenu.keySet()) {
                all.add(idmenu.get(DishID));
            }
            MyUtil.printForDishByPage(all, true, Integer.parseInt(n), Integer.parseInt(m));
        }
    }

}
