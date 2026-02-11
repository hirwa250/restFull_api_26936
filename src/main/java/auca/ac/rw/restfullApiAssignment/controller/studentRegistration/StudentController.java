package ac.rw.restfullApiAssignment.controller.studentRegistration;

import ac.rw.restfullApiAssignment.model.studentRegistration.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    private List<Student> students = new ArrayList<>();
    private Long nextId = 1L;
    
    // Initialize with 5 sample students
    public StudentController() {
        students.add(new Student(nextId++, "John", "Doe", "john.doe@university.com", 
                                "Computer Science", 3.8));
        students.add(new Student(nextId++, "Jane", "Smith", "jane.smith@university.com", 
                                "Computer Science", 3.9));
        students.add(new Student(nextId++, "Michael", "Johnson", "michael.j@university.com", 
                                "Business", 3.2));
        students.add(new Student(nextId++, "Emily", "Brown", "emily.b@university.com", 
                                "Engineering", 3.6));
        students.add(new Student(nextId++, "David", "Wilson", "david.w@university.com", 
                                "Computer Science", 3.5));
    }
    
    // GET /api/students - Get all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    // GET /api/students/{studentId} - Get student by ID
    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return new ResponseEntity<>(student, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // GET /api/students/major/{major} - Get students by major
    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {
        List<Student> results = new ArrayList<>();
        
        for (Student student : students) {
            if (student.getMajor().equalsIgnoreCase(major)) {
                results.add(student);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/students/filter?gpa={minGpa} - Filter by minimum GPA
    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterByGpa(@RequestParam Double gpa) {
        List<Student> results = new ArrayList<>();
        
        for (Student student : students) {
            if (student.getGpa() >= gpa) {
                results.add(student);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // POST /api/students - Register new student
    @PostMapping
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        student.setStudentId(nextId++);
        students.add(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }
    
    // PUT /api/students/{studentId} - Update student
    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, 
                                                  @RequestBody Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                updatedStudent.setStudentId(studentId);
                students.set(i, updatedStudent);
                return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}