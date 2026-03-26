
import java.util.*;

class Student {
    int id;
    String name;
    String email;

    Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return id + " " + name + " " + email;
    }
}

class StudentDAO {

    private Map<Integer, Student> db = new HashMap<>();

    public boolean addStudent(int id, String name, String email) {
        if (db.containsKey(id)) return false;
        db.put(id, new Student(id, name, email));
        return true;
    }

    public void getStudentById(int id) {
        Student s = db.get(id);
        if (s != null)
            System.out.println(s);
        else
            System.out.println("Not found");
    }

    public void getAllStudents() {
        for (Student s : db.values()) {
            System.out.println(s);
        }
    }

    public boolean updateStudentEmail(int id, String newEmail) {
        Student s = db.get(id);
        if (s != null) {
            s.email = newEmail;
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        return db.remove(id) != null;
    }
}

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.addStudent(1, "Asha", "asha@gmail.com");
        dao.addStudent(2, "Rahul", "rahul@gmail.com");

        dao.getStudentById(1);
        dao.getAllStudents();

        dao.updateStudentEmail(1, "asha_new@gmail.com");
        dao.getStudentById(1);

        dao.deleteStudent(2);
        dao.getAllStudents();
    }
}
