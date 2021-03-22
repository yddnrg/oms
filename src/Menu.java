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

            tmp.delete(0, tmp.length() - 1);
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

    public void changeDish(String option, String str)
    {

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
        List<Dish> id = new ArrayList<Dish>();
        for (String string : menu.keySet())
        {
            if (containKey(menu.get(string).getName(), key))
            {
                id.add(menu.get(string));
            }
        }
        if (id.isEmpty())
        {
            System.out.println("Dish does not exist");
        }
        else
        {
            Comparator cmp = new MyComparator();
            Collections.sort(id, cmp);
            for (Dish dish : id)
            {
                System.out.println(dish.toString());
            }
        }
        return id;
    }

    public void printAll()
    {

    }

}

class MyComparator implements Comparator<Dish>
{
    @Override
    public int compare(Dish str1, Dish str2)
    {
        if (str1.getDID().charAt(0) == 'H' && (str2.getDID().charAt(0) == 'C' || str2.getDID().charAt(0) == 'O'))
        {
            return -1;
        }
        else if (str1.getDID().charAt(0) == 'C' && str2.getDID().charAt(0) == 'O')
        {
            return -1;
        }
        else if (str1.getDID().charAt(0) == str2.getDID().charAt(0))
        {
            return str1.getDID().compareTo(str2.getDID()) > 0 ? 1 : -1;
        }
        else
        {
            return 1;
        }
    }
}