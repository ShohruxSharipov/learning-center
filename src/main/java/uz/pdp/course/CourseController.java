package uz.pdp.course;

import jakarta.validation.Valid;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final String uploadFolder = System.getProperty("user.home") + "/learning-center-uploads/course";

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(@RequestParam(value = "search", required = false) String search,
                       @RequestParam(value = "maxPrice", required = false) Double maxPrice,
                       Model model) {
        model.addAttribute("courses", courseService.findAll(search, maxPrice));
        model.addAttribute("search", search);
        model.addAttribute("maxPrice", maxPrice);
        return "course/list";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id) {
        ModelAndView modelAndView = new ModelAndView("course/view");
        modelAndView.addObject("course", courseService.findById(id));
        return modelAndView;
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("course", new Course());
        return "course/add";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("course") Course course,
                      BindingResult result,
                      @RequestParam("file") MultipartFile file) throws IOException {
        if (result.hasErrors()) {
            return "course/add";
        }
        if (!file.isEmpty()) {
            String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
            String fileName = UUID.randomUUID() + "." + extension;

            File folder = new File(uploadFolder);
            folder.mkdirs();
            file.transferTo(new File(folder, fileName));

            course.setImage(fileName);
        }
        courseService.save(course);
        return "redirect:/courses";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        courseService.delete(id);
        return "redirect:/courses";
    }

    @GetMapping("/image/{name:.+}")
    public ResponseEntity<Resource> image(@PathVariable("name") String name) {
        Resource resource = new FileSystemResource(uploadFolder + "/" + name);
        return ResponseEntity.ok(resource);
    }
}
