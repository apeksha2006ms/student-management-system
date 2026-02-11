import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Scanner sc=new Scanner(System.in);
        StudentManager manager=new StudentManager();
        while(true){
            System.out.println("\n---Student Management System---");
            System.out.println("1.Add Student");
            System.out.println("2.view Student");
            System.out.println("3.Search");
            System.out.println("4.Delete");
            System.out.println("5.update");
            System.out.println("6.exit");
            int choice=sc.nextInt();
            if(choice==1){
                System.out.println("Enter ID: ");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Name: ");
                String name=sc.nextLine();
                System.out.println("Enter Age: ");
                int age=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Course: ");
                String course=sc.nextLine();
                Student s=new Student(id,name,age,course);
                manager.addStudent(s);
            }
            else if(choice ==2){
                manager.viewStudents();
            }
            else if(choice==3){
                System.out.println("enter student id to search");
                int id=sc.nextInt();
                manager.searchStudent(id);
            }
            else if(choice==4){
                System.out.println("Enter id of student to be deleted");
                int id=sc.nextInt();
                manager.deleteStudent(id);
            }
            else if(choice==5){
                System.out.println("Enter id of student to be update");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter name: ");
                String name=sc.nextLine();
                System.out.println("Enter Age: ");
                int age=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Course: ");
                String course=sc.nextLine();
                manager.updateStudent(id,name,age,course);
            }
            else if(choice==6){
                System.out.println("Exiting...");
                break;
            }
            else{
                System.out.println("Invalid Choice");
            }
        }

    }
}

