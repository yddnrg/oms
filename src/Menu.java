import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Menu
{

    private HashMap<String, Dish> idmenu = new HashMap<String, Dish>();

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
        if (idmenu.containsKey(DID))
        {
            System.out.println(MyUtil.HAVE_DISH);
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
                idmenu.put(DID, dish);
                System.out.println("Add dish success");
            }
        }

    }

    public void changeDish(String option, String id, String str)
    {
        Dish dish = new Dish();
        if (!idmenu.containsKey(id))
        {
            System.out.println(MyUtil.NO_DISH);
            dish = null;
        }
        else
        {
            dish = idmenu.get(id);
        }

        if (dish != null)
        {
            switch (option)
            {
                case "-n":
                    dish.setName(str);
                    System.out.println("Update dish's name success");
                    break;
                case "-t":
                    if (!Dish.checkTot(str))
                    {
                        System.out.println(MyUtil.CHANG_DISH_ERROR);
                    }
                    else
                    {
                        dish.setPrice(Integer.parseInt(str));
                        System.out.println("Update dish's total success");
                    }
                    break;
                case "-p":
                    if (!Dish.checkPrice(str))
                    {
                        System.out.println(MyUtil.CHANG_DISH_ERROR);
                    }
                    else
                    {
                        dish.setPrice(Double.parseDouble(str));
                        System.out.println("Update dish's price success");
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
        else if (!idmenu.containsKey(ID))
        {
            System.out.println(MyUtil.NO_DISH);
            return null;
        }
        else
        {
            System.out.println(idmenu.get(ID).toString());
            return idmenu.get(ID);
        }
    }

    public List<Dish> searchDishByKey(String key)
    {
        List<Dish> found = new ArrayList<Dish>();
        for (String DishID : idmenu.keySet())
        {
            if (containKey(idmenu.get(DishID).getName(), key))
            {
                found.add(idmenu.get(DishID));
            }
        }
        if (found.isEmpty())
        {
            System.out.println(MyUtil.NO_DISH);
        }
        else
        {
            Comparator cmp = new DishComparator();
            Collections.sort(found, cmp);
            for (int i = 0; i < found.size(); i++)
            {
                System.out.println((i + 1) + ". " + found.get(i).toString());
            }
        }
        return found;
    }

    public void printAll()
    {
        List<Dish> all = new ArrayList<Dish>();
        for (String DishID : idmenu.keySet())
        {
            all.add(idmenu.get(DishID));
        }
        if (all.isEmpty())
        {
            System.out.println("Empty Menu");
        }
        else
        {
            Comparator cmp = new DishComparator();
            Collections.sort(all, cmp);
            for (int i = 0; i < all.size(); i++)
            {
                System.out.println((i + 1) + ". " + all.get(i).toString());
            }
        }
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