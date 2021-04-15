import java.util.HashMap;

public class PersonList {
    private HashMap<String, Person> personMap = new HashMap<String, Person>();

    public HashMap<String, Person> getPersonMap() {
        return personMap;
    }

    // 向下转型Person对象并加入map
    public void newPerson(String name, String sexString, String phoneNum, String PID, String type) {
        Person person = newPersonWithPID(name, sexString, phoneNum, PID, type);
        if (person != null) {
            switch (type) {
            case MyUtil.SUDO_CUSTOMER:
                Customer customer = (Customer) person;
                personMap.put(PID, customer);
                break;
            case MyUtil.SUDO_WAITER:
                Waiter waiter = (Waiter) person;
                personMap.put(PID, waiter);
                break;
            case MyUtil.SUDO_COOK:
                Cook cook = (Cook) person;
                personMap.put(PID, cook);
                break;
            default:
            }
        }
    }

    // 检查PID格式并输出错误，返回如果错误返回null，否则返回一个person对象
    private Person newPersonWithPID(String name, String sexString, String phoneNum, String PID, String type) {
        Person person = Person.newSudoPerson(name, sexString, phoneNum);
        if (person != null) {
            if (!Person.checkPID(PID)) {
                System.out.println(type + " " + MyUtil.SUDO_PID_ERROR);
                person = null;
            } else if (personMap.containsKey(PID)) {
                System.out.println(type + " " + MyUtil.SUDO_PID_EXISTS);
                person = null;
            } else {
                person.setPID(PID);
            }
        }
        return person;
    }
}
