import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> newStudents) {

        students.addAll(newStudents);

        StringBuilder result = new StringBuilder();

        for (Student s : students) {
            result.append(s.getFirstName())
                    .append(" ")
                    .append(s.getLastName())
                    .append("\n");
        }

        return result.toString();
    }

    @GetMapping("/students")
    public String getStudents(@RequestHeader(value = "Accept", defaultValue = "text/plain") String accept) {

        if (!accept.equals("text/plain")) {
            return "Format non supporté";
        }

        StringBuilder result = new StringBuilder();

        for (Student s : students) {
            result.append(s.getFirstName())
                    .append(" ")
                    .append(s.getLastName())
                    .append("\n");
        }

        return result.toString();
    }
}