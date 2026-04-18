import java.io.*;
import java.util.*;

public class StudentManager {
    private static final String FILE_NAME = "students.txt";

    public void addStudent(Student student) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));
        bw.write(student.toString());
        bw.newLine();
        bw.close();
    }

    public List<Student> getAllStudents() throws IOException {
        List<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return list;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        while ((line = br.readLine()) != null) {
            list.add(Student.fromString(line));
        }
        br.close();
        return list;
    }

    public void updateStudent(int id, String newName, double newMarks) throws IOException {
        List<Student> list = getAllStudents();

        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
        for (Student s : list) {
            if (s.getId() == id) {
                s.setName(newName);
                s.setMarks(newMarks);
            }
            bw.write(s.toString());
            bw.newLine();
        }
        bw.close();
    }

    public void deleteStudent(int id) throws IOException {
        List<Student> list = getAllStudents();

        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
        for (Student s : list) {
            if (s.getId() != id) {
                bw.write(s.toString());
                bw.newLine();
            }
        }
        bw.close();
    }
}