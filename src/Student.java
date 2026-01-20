import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
@Data
@AllArgsConstructor
@Getter
public class Student {
    private String id;
    private String name;
    Map<String, Double> grades;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }

    public void addGrade(String subject, double grade){
        grades.put(subject,grade);
    }

    public double calculateAverage() {
        if (grades.isEmpty()) return 0;

        double total = 0;
        for (double g : grades.values()) {
            total += g;
        }
        return total / grades.size();
    }
}
