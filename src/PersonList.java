import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class PersonList {
    private HashMap<String, Person> personMap = new HashMap<String, Person>();

    public HashMap<String, Person> getPersonMap() {
        return personMap;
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
            } else if(!checkRepeat(personMap, person)){
                System.out.println("重复助教没给");
            }else{
                person.setPID(PID);
            }
        }
        return person;
    }

    public static boolean checkRepeat(HashMap<String, Person> personMap, Person person) {
        for (String PID : personMap.keySet()) {
            if (MyUtil.containName(personMap, person.getName()) != null
                    || MyUtil.containPhone(personMap, person.getPhoneNum()) != null) {
                return false;
            }
        }
        return true;
    }

    // 向下转型Person对象并加入map
    public void newPerson(String name, String sexString, String phoneNum, String PID, String type) {
        Person person = newPersonWithPID(name, sexString, phoneNum, PID, type);
        if (person != null) {
            switch (type) {
            case MyUtil.SUDO_CUSTOMER:
                Customer customer = (Customer) person;
                personMap.put(PID, (Person)customer);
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
            System.out.println("Add new " + type.toLowerCase() + " success");
        }
    }

    public void deletePerson(String PID, String type) {
        if (!Person.checkPID(PID)) {
            System.out.println(type + " " + MyUtil.SUDO_PID_ERROR);
        } else if (!personMap.containsKey(PID)) {
            System.out.println("D-" + type + " PID doesn't exist");
        } else {
            personMap.remove(PID);
            System.out.println("Delete " + type.toLowerCase() + " success");
        }
    }

    public void printAll() {
        List<Person> all = new ArrayList<Person>();
        for (String PersonID : personMap.keySet()) {
            all.add(personMap.get(PersonID));
        }
        printPersonList(all, true);

    }

    public void printPersonList(List<Person> personList, boolean all) {
        if (personList.isEmpty()) {
            System.out.println(all ? MyUtil.SUDO_EMPTY : MyUtil.NO_DISH);
        } else {
            Comparator cmp = new PersonComparator();
            Collections.sort(personList, cmp);
            MyUtil.printComparedPersonList(personList, 0, personList.size());
        }

    }

    public void loginByID(String PID, String PWD) {
        Person person;
        if (!Person.checkPID(PID)) {
            System.out.println(MyUtil.SUDO_PID_ERROR);
        } else if (!personMap.containsKey(PID)) {
            System.out.println("Pid not exsit");
        } else {
            person = personMap.get(PID);
            if (PWD.equals(person.getPWD())) {
                System.out.println(MyUtil.SUDO_LOGIN_SUCCESS);
                LoginCommand.loginCommand(person);
            } else {
                System.out.println(MyUtil.SUDO_PWD_UNMATCHED);
            }
        }
    }

    public void loginByName(String name, String PWD) {
        Person person;
        if (!Person.checkName(name)) {
            System.out.println("Pname illegal");
        } else if (MyUtil.containName(personMap, name) == null) {
            System.out.println("Pname not exsit");
        } else {
            person = MyUtil.containName(personMap, name);
            if (PWD.equals(person.getPWD())) {
                System.out.println(MyUtil.SUDO_LOGIN_SUCCESS);
                LoginCommand.loginCommand(person);
            } else {
                System.out.println(MyUtil.SUDO_PWD_UNMATCHED);
            }
        }
    }

}

class PersonComparator implements Comparator<Person> {
    @Override
    public int compare(Person p1, Person p2) {
        // TODO Auto-generated method stub
        if (p1 instanceof Customer && (p2 instanceof Waiter || p2 instanceof Cook)) {
            return -1;
        } else if (p2 instanceof Waiter && p2 instanceof Cook) {
            return -1;
        } else if (p1.getClass().equals(p2.getClass())) {
            return p1.getPID().compareTo(p2.getPID()) > 0 ? 1 : -1;
        } else {
            return 1;
        }
    }
}