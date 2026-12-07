import java.util.*;

class Student
{
    int id;
    String name;

    Student(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

    public boolean equals(Object obj)
    {
        Student s=(Student)obj;
        return id==s.id && name.equals(s.name);
    }
}

public class ObjectDemo
{
    public static void main(String args[])
    {
        Student s1=new Student(101,"Harshad");
        Student s2=new Student(101,"Harshad");
        Student s3=s1;

        System.out.println("s1 == s2: "+(s1==s2));
        System.out.println("s1.equals(s2): "+s1.equals(s2));

        System.out.println("s1 == s3: "+(s1==s3));
        System.out.println("s1.equals(s3): "+s1.equals(s3));

        System.out.println("Hashcode of s1: "+s1.hashCode());
        System.out.println("Hashcode of s2: "+s2.hashCode());
        System.out.println("Hashcode of s3: "+s3.hashCode());
    }
}