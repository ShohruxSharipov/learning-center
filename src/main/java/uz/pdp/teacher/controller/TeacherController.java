package uz.pdp.teacher.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.teacher.exception.FileTooLargeException;
import uz.pdp.teacher.exception.InvalidFileTypeException;
import uz.pdp.teacher.model.Teacher;
import uz.pdp.teacher.service.FileStorageService;
import uz.pdp.teacher.service.TeacherService;

import java.io.File;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;
    private final FileStorageService storage;

    public TeacherController(TeacherService teacherService, FileStorageService storage) {
        this.teacherService = teacherService;
        this.storage = storage;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", teacherService.findAll());
        return "teacher/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "teacher/add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute Teacher teacher,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "cvFile", required = false) MultipartFile cvFile
    ) {

        if (cvFile != null && !cvFile.isEmpty()) {
            if (!"application/pdf".equals(cvFile.getContentType())) {
                throw new InvalidFileTypeException();
            }
            if (cvFile.getSize() > 2 * 1024 * 1024) {
                throw new FileTooLargeException();
            }

            teacher.setCv(storage.save(cvFile));
        }

        if (!file.isEmpty()) {
            teacher.setPhoto(storage.save(file));
        }

        teacherService.save(teacher);
        return "redirect:/teachers";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id) {
        ModelAndView modelAndView = new ModelAndView("teacher/view");
        modelAndView.addObject("teacher", teacherService.findById(id));
        return modelAndView;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        teacherService.delete(id);
        return "redirect:/teachers";
    }

    @GetMapping("/image/{name:.+}")
    public ResponseEntity<Resource> image(@PathVariable("name") String name) {
        File file = storage.getFile(name);
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(new FileSystemResource(file));
    }

    @GetMapping("/cv/{name:.+}")
    public ResponseEntity<Resource> cv(@PathVariable("name") String name) {
        File file = storage.getFile(name);
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + name + "\"")
                .body(new FileSystemResource(file));
    }

}
