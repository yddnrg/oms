public class DishDoneList {
    private static DishDoneList instance;
    private DishDoneList() {
    }

    public static DishDoneList getInstance() {
        if (instance == null)
            instance = new DishDoneList();
        return instance;
    }
}
