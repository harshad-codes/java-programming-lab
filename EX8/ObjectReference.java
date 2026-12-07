class Student
{
    int id;
    String name;

    Student(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

    void display()
    {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
    }
}

public class ObjectReference
{
    public static void main(String args[])
    {
        Student s1=new Student(101,"Harshad");
        Student s2=s1;

        System.out.println("Before modification:");
        s1.display();

        System.out.println("Hashcode of s1: "+s1.hashCode());
        System.out.println("Hashcode of s2: "+s2.hashCode());

        s2.name="Achu";

        System.out.println("\nAfter modification:");
        s1.display();
        s2.display();

        System.out.println("Hashcode of s1: "+s1.hashCode());
        System.out.println("Hashcode of s2: "+s2.hashCode());
    }
}