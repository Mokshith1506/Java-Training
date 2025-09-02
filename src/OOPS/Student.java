package OOPS;

public class Student {
    //Attributes of a class are below
    String name; //Instance variable (object) -> object variable
    int usn;
    static String college; // Class variable

    //Constructor
    Student(String n,int u){
        name = n;
        usn = u;
        college = "JIT";

    }
    void printDetails(){
        System.out.println("Name: "+name);
        System.out.println("Usn: "+usn);
        System.out.println("College: "+college);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Mokshith",90);
        s1.printDetails();
    }

}
