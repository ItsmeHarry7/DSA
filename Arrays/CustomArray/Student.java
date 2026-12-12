package Arrays.CustomArray;

import java.util.Scanner;

public class Student {
    String name;
    int marks;
    int id;

    Student(String name, int marks, int id) {
        this.name = name;
        this.marks = marks;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Name :" + name + " Marks : " + marks + "  Id : " + id;
    }

    public static void main(String[] args) {
        Student student[] = new Student[6];
        student[0] = new Student("Harish", 90, 101);
        student[1] = new Student("Raj", 40, 101);
        student[2] = new Student("Rahul", 60, 101);
        student[3] = new Student("Mikey", 50, 101);
        student[4] = new Student("Ayan", 30, 101);
        student[5] = new Student("dazai", 10, 101);

        for(Student ele : student){
            System.out.println(ele);
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");
        String search = sc.next();
        boolean resp = searchData(student,search);
        System.out.println((resp)?search+" : found ":"not found");
        sc.close();
    }

    public static boolean searchData(Student student[],String search){
        for (Student ele : student) {
            if((search.equalsIgnoreCase(ele.name))){
                return true;
            }
        }
        return false;
        
    }
}
