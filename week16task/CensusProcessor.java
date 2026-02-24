package week16task;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;


/**
 * Write a description of class censourprocesser here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class CensusProcessor
{
   


    // Parse CSV into Student array
    public static Student[] parseCSV(String[] csvData) {
        List<Student> students = new ArrayList<>();
        for (int i = 1; i < csvData.length; i++) { 
            String line = csvData[i].trim();
            if (line.isEmpty()) continue;
            String[] fields = line.split(",");
            try {
                String name = fields[0].trim();
                int age = Integer.parseInt(fields[1].trim());
                String school = fields[2].trim();
                int grade = Integer.parseInt(fields[3].trim());
                String citizenship = fields[4].trim();
                String phone = fields[5].trim();
                students.add(new Student(name, age, school, grade, citizenship, phone));
            } catch (Exception e) {
                System.out.println("Skipping invalid row: " + line);
            }
        }
        return students.toArray(new Student[0]);
    }

    // Validate citizenship
    public static boolean isValidCitizenship(String cit) {
        if (cit.length() != 10) return false;
        if (cit.charAt(2) != '-') return false;
        for (int i = 0; i < 10; i++) {
            if (i == 2) continue;
            if (!Character.isDigit(cit.charAt(i))) return false;
        }
        return true;
    }

    // Stats methods
    public static double averageAge(Student[] students) {
        int sum = 0;
        for (Student s : students) sum += s.getAge();
        return students.length > 0 ? (double) sum / students.length : 0;
    }

    public static Student findLongestName(Student[] students) {
        if (students.length == 0) return null;
        Student longest = students[0];
        for (Student s : students) {
            if (s.getName().length() > longest.getName().length()) longest = s;
        }
        return longest;
    }

    // Generate report
    public static String generateCensusReport(Student[] students) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== NEPAL STUDENT CENSUS REPORT =====\n\n");

        int valid = 0, invalid = 0;
        for (Student s : students) {
            if (isValidCitizenship(s.getCitizenship())) valid++;
            else invalid++;
        }
        sb.append(String.format("Total Students: %d | Valid: %d | Invalid: %d\n\n",
                students.length, valid, invalid));

        sb.append(String.format("%-6s %-20s %-4s %-6s %-5s %-20s\n",
                "Init", "Name", "Age", "Grade", "Valid", "School"));
        sb.append("-------------------------------------------------------------\n");

        for (Student s : students) {
            sb.append(String.format("%-6s %-20s %-4d %-6d %-5s %-20s\n",
                    s.getNameInitials(),
                    s.getName(),
                    s.getAge(),
                    s.getGrade(),
                    isValidCitizenship(s.getCitizenship()) ? "Yes" : "No",
                    s.getSchool()));
        }

        sb.append("\n--- Statistics ---\n");
        sb.append(String.format("Average Age: %.2f\n", averageAge(students)));
        sb.append("Longest Name: " + findLongestName(students).getName() + "\n");

        Map<String, Integer> schoolCounts = new HashMap<>();
        for (Student s : students) {
            schoolCounts.put(s.getSchool(), schoolCounts.getOrDefault(s.getSchool(), 0) + 1);
        }
        sb.append("Students per School:\n");
        for (String school : schoolCounts.keySet()) {
            sb.append(String.format("%-20s : %d\n", school, schoolCounts.get(school)));
        }

        return sb.toString();
    }

}