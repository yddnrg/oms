import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Menu
{

    private HashMap<String, Dish> menu = new HashMap<String, Dish>();

    Menu()
    {

    }

    private boolean containKey(String str, String key)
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

    public void addDish(String DID, String name, String price, String tot)
    {
        if (menu.containsKey(DID))
        {
            System.out.println("Dish exists");
        }
        else
        {
            Dish dish = Dish.newDish(DID, name, price, tot);
            if (dish == null)
            {
                System.out.println("New dish input illegal");
            }
            else
            {
                menu.put(DID, dish);
                System.out.println("Add dish success");
            }
        }

    }

    public void changeDish(String option, String id, String str)
    {
        Dish dish = this.searchDishByID(id);
        if (dish != null)
        {
            switch (option)
            {
                case "-n":
                    dish.setName(str);
                    System.out.println("Update dish's total success");
                    break;
                case "-t":
                    if (!Dish.checkPrice(str))
                    {
                        System.out.println("Change dish illegal");
                    }
                    else
                    {
                        dish.setPrice(Double.parseDouble(str));
                        System.out.println("Update dish's total success");
                    }
                    break;
                case "-p":
                    if (!Dish.checkTot(str))
                    {
                        System.out.println("Change dish illegal");
                    }
                    else
                    {
                        dish.setPrice(Integer.parseInt(str));
                        System.out.println("Update dish's total success");
                    }
                    break;
                default:
                    break;
            }
        }
    }

    public Dish searchDishByID(String ID)
    {
        if (!Dish.checkID(ID))
        {
            System.out.println("Did input illegal");
            return null;
        }
        else if (!menu.containsKey(ID))
        {
            System.out.println("Dish does not exist");
            return null;
        }
        else
        {
            System.out.println(menu.get(ID).toString());
            return menu.get(ID);
        }

    }

    public List<Dish> searchDishByKey(String key)
    {
        List<Dish> finded = new ArrayList<Dish>();
        for (String DishID : menu.keySet())
        {
            if (containKey(menu.get(DishID).getName(), key))
            {
                finded.add(menu.get(DishID));
            }
        }
        if (finded.isEmpty())
        {
            System.out.println("Dish does not exist");
        }
        else
        {
            Comparator cmp = new MyComparator();
            Collections.sort(finded, cmp);
            for (int i = 0; i < finded.size(); i++)
            {
                System.out.println((i + 1) + ". " + finded.get(i).toString());
            }
        }
        return finded;
    }

    public void printAll()
    {
        List<Dish> all = new ArrayList<Dish>();
        for (String DishID : menu.keySet())
        {
            all.add(menu.get(DishID));
        }
        if (all.isEmpty())
        {
            System.out.println("Empty Menu");
        }
        else
        {
            Comparator cmp = new MyComparator();
            Collections.sort(all, cmp);
            for (int i = 0; i < all.size(); i++)
            {
                System.out.println((i + 1) + ". " + all.get(i).toString());
            }
        }
    }

}

class MyComparator implements Comparator<Dish>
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