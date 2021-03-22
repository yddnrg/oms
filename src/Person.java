public class Person
{
    private String name;
    private char sex;
    private String phoneNum;

    public void setName(String name)
    {
        this.name = name;
    }

    public void setSex(char sex)
    {
        this.sex = sex;
    }

    public void setPhoneNum(String phoneNum)
    {
        this.phoneNum = phoneNum;
    }

    public String getName()
    {
        return name;
    }

    public char getSex()
    {
        return sex;
    }

    public String getPhoneNum()
    {
        return phoneNum;
    }

    public static boolean checkSex(String sexString)
    {
        if (sexString.length() != 1)
            return false;
        char sex = sexString.charAt(0);
        if (sex == 'M' || sex == 'F')
        {
            return true;
        }
        return false;
    }

    public static boolean checkNum(String phoneNum)
    {
        int len = phoneNum.length();
        if (len != 11)
            return false;
        for (int i = 0; i < len; i++)
            if (!Character.isDigit(phoneNum.charAt(i)))
                return false;
        int part1 = Integer.parseInt(phoneNum.substring(0, 3));
        int part2 = Integer.parseInt(phoneNum.substring(3, 7));
        int part3 = Integer.parseInt(phoneNum.substring(7, 10));
        int part4 = Integer.parseInt(phoneNum.substring(10, 11));

        if ((part1 >= 130 && part1 <= 187) && (part2 >= 0 && part2 <= 9999) && (part3 >= 31 && part3 <= 71)
                && (part4 == 0 || part4 == 1))
        {
            return true;
        }
        return false;

    }

    public static Person addPerson(String name, String sexString, String phoneNum)
    {

        Person tmp_person = new Person();
        if (checkSex(sexString) && checkNum(phoneNum)// 合法的条件下检查性别与尾号是否匹配
                && ((sexString.charAt(0) == 'M' && phoneNum.charAt(10) == '0') || (sexString.charAt(0) == 'F' && phoneNum.charAt(10) == '1')))
        {
            tmp_person.name = name;
            tmp_person.phoneNum = phoneNum;
            tmp_person.sex = sexString.charAt(0);
            return tmp_person;
        }
        else
        {
            if (!checkSex(sexString))
            {
                System.out.println("Sex illegal");
            }
            else
            {
                System.out.println("Phone number illegal");
            }
            return null;
        }
    }

    public String toString()
    {
        return String.format("Name:%s%nSex:%c%nPhone:%s", name, sex, phoneNum);

    }

}
