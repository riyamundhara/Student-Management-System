import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    // Add a new student
    public void addStudent(Student student) 
    {
        students.add(student);
    }

    // View all students
    public void viewStudents()
    {
        for (Student s : students) 
        {
            System.out.println(s);
        }
    }

    // Search student by ID
    public Student searchStudent(int id)
    {
        for (Student s : students) 
        {
            if (s.getId() == id) 
            {
                return s;
            }
        }
        return null;
    }

    // Delete student by ID
    public boolean deleteStudent(int id) 
    {
        Student s = searchStudent(id);
        if (s != null) 
        {
            students.remove(s);
            return true;
        }
        return false;
    }

    // Update student
    public boolean updateStudent(int id, String newName, int newAge, String newGrade, String newEmail) 
    {

        Student s = searchStudent(id);
        if (s != null) 
        {
            s.setName(newName);
            s.setAge(newAge);
            s.setGrade(newGrade);
            s.setEmail(newEmail);
            return true;
        }
        return false;
    }

    // Getter for list (useful for saving/loading from file)
    public ArrayList<Student> getStudents() 
    {
        return students;
    }

    // Setter for list (useful for loading from file)
    public void setStudents(ArrayList<Student> students) 
    {
        this.students = students;
    }
}
