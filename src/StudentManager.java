import java.util.ArrayList;
import java.util.Scanner;
public class StudentManager {
    Scanner sc=new Scanner(System.in);
    private ArrayList<Student> students;
    public StudentManager(){
        students=new ArrayList<>();
    }

    public void addStudent(Student student){
        students.add(student);
        System.out.println("student added successfully");
    }

    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("NO Students found");
            return;
        }
        for(Student s : students){
            System.out.println(s);
            System.out.println("--------------------------------");
        }
    }

    public void searchStudent(int id){
        for(Student s:students) {
            if (s.getId() == id) {
                System.out.println("student found");
                System.out.println("ID: " + s.getId());
                System.out.println("name: " + s.getName());
                System.out.println("age: " + s.getAge());
                System.out.println("Course: " + s.getCourse());
                return;
            }
        }
            System.out.println("student not found");
    }
    public void deleteStudent(int id){
            for(int i=0;i<students.size();i++){
                if(id==students.get(i).getId()) {
                    students.remove(i);
                    System.out.println("student data deleted successfully");
                    return;
                }
            }

        System.out.println("student not found");
    }
    public void updateStudent(int id,String name,int age,String course){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==id){
                Student s=students.get(i);
                s.setName(name);
                s.setAge(age);
                s.setCourse(course);
                System.out.println("student data updated successfully");
                return;
            }
        }
        System.out.println("id not found");
    }

}
