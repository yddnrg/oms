import java.util.HashMap;
import java.util.Vector;

public class Menu {

    private HashMap<String, Dish> menu = new HashMap<String, Dish>();

    Menu() {

    }

    public Dish getDishById(String did) {
        return null;

    }

    public Vector<Dish> getDIshByKeyWord(String keyword) {
        return null;

    }

    public void addDish(String DID, String name, String price, String tot) {
        if (menu.containsKey(DID)) {
            System.out.println("Dish exists");
        } else {
            Dish dish = Dish.newDish(DID, name, price, tot);
            if (dish == null) {
                System.out.println("New dish input illegal");
            } else {
                menu.put(DID, dish);
                System.out.println("Add dish success");
            }
        }

    }

    public void changeDish(String option, String str) {

    }

    public void searchDishByID(String ID) {
        if(!Dish.checkID(ID)){
            System.out.println("Did input illegal");
        }else if(!menu.containsKey(ID)){
            System.out.println("Dish does not exist");
        }else{
            System.out.println(menu.get(ID).toString());
        }
        
    }

    public void printAll() {

    }

}
