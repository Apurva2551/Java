public class student {
    int rno;
    String name;
    double marks;

    void display()
    {
        System.out.println("Roll Number is " +rno);
        System.out.println("Name is " +name);
        System.out.println("Marks is " +marks);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        student s1 = new student();
        s1.rno = 1;
        s1.name = "Ritvik";
        s1.marks = 98.9;
        s1.display();

        student s2 = new student();
        s2.rno = 2;
        s2.name = "Gulki";
        s2.marks = 95.0;
        s2.display();

    }

}
