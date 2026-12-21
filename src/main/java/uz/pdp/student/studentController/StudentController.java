package uz.pdp.student.studentController;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.student.Students;
import uz.pdp.student.studentExceptionHandler.StudentNotFoundExeption;
import uz.pdp.student.studentsDAO.StudentDAO;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;


@Controller
public class StudentController {
    private final String uploadPhoto = "C:/Users/user/Desktop/learning-center/src/main/java/uz/pdp/images";
    private final StudentDAO studentDAO;

    public StudentController(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @GetMapping("/students")
    public String save(Model model) {
        model.addAttribute("students", studentDAO.findAll());
        return "student/list";
    }

    /*@PostMapping("/students")
    public String saveStudent(
            @ModelAttribute Students students
    ) {

        Students students1 = Students.builder()
                .firstName(students.getFirstName())
                .phone(students.getPhone())
                .age(students.getAge())
                .active(students.isActive())
                .photo(students.getPhoto())
                .build();
        studentDAO.save(students1);
        return "redirect:/students";
    }*/

    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Students());
        return "student/add";
    }

    @PostMapping("/students")
    public String addStudent(
            @Valid
            @ModelAttribute("student") Students students,
            BindingResult bindingResult,
            @RequestParam(name = "photoFile") MultipartFile file
    ) throws IOException {
        if(bindingResult.hasErrors()) {
            System.out.println(bindingResult);
            return "student/add";
        }
        if (file != null && !file.isEmpty()) {
            Path path = Paths.get(uploadPhoto);
            Files.createDirectories(path);
            Path originName = Paths.get(Objects.requireNonNull(file.getOriginalFilename())).getFileName();
            String fileName = UUID.randomUUID() + "." + originName;
            Path filePath = path.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            students.setPhoto(fileName);
        }
        studentDAO.save(students);
        return "redirect:/students";
    }

    @GetMapping("/students/{id}")
    public String getById(@PathVariable("id") int id, Model model) {
        Students studentById = studentDAO.findStudentById(id);
        model.addAttribute("student", studentById);
        return "student/view";
    }

    @PostMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable("id") int id) throws IOException {
        Students studentById = studentDAO.findStudentById(id);
        if (studentById.getPhoto() != null && !studentById.getPhoto().isEmpty()) {
            Path path = Paths.get(uploadPhoto).resolve(studentById.getPhoto());
            Files.deleteIfExists(path);
        }
        studentDAO.deleteStudentById(id);
        return "redirect:/students";
    }

}
