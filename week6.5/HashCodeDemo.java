class Student
{
    int id;
    String name;

    Student()
    {
        id=0;
        name="";
    }

    void display()
    {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
    }
}

public class HashCodeDemo
{
    public static void main(String args[])
    {
        Student s1=new Student();
        Student s2;

        s1.id=101;
        s1.name="Harshad";

        s2=s1;

        System.out.println("Object 1:");
        s1.display();

        System.out.println("Object 2:");
        s2.display();

        System.out.println("Hashcode of Object 1: "+s1.hashCode());
        System.out.println("Hashcode of Object 2: "+s2.hashCode());
    }
}