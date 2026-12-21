package uz.pdp.group.classes;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.validation.Valid;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Controller
@RequestMapping("/groups")
public class GroupController {

    private  final GroupService groupService;


    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }



    @GetMapping
    public String list(@CookieValue(value = "lastGroup", required = false) String lastGroup, Model model) {
        var groups = groupService.getGroupList();

        model.addAttribute("groups", groups);
        model.addAttribute("lastGroup", lastGroup);

        return "group/list";
    }


    @GetMapping("/{id}")
    public ModelAndView  viewGroup(@PathVariable("id")Integer id,HttpServletResponse response){
        Group group = groupService.findGroupById(id);
        Cookie cookie = new Cookie("lastGroup",group.getName());
        cookie.setPath("/");
        response.addCookie(cookie);

        ModelAndView modelAndView = new ModelAndView("group/view");
        modelAndView.addObject("group", group);
        return modelAndView;
    }



    @GetMapping("/{id}/join")
    public String join(@PathVariable("id") Integer id) {
        groupService.addStudentIntoG(id);
        return "redirect:/groups/" + id;
    }



    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        groupService.removeGroup(id);
        return "redirect:/groups";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("group", new Group());
        return "group/add";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("group") Group group, BindingResult result, @RequestParam("file") MultipartFile file) throws IOException {
//        System.out.println("mistakes " + result.getAllErrors());
        if (result.hasErrors()) {
            return "group/add";
        }

        if (!file.isEmpty()) {
            String original = file.getOriginalFilename();
            String extension = (original != null && original.contains("."))
                    ? original.substring(original.lastIndexOf('.')) : "";

            String fileName = UUID.randomUUID() + extension;
            Path folder = Path.of(System.getProperty("user.home"), "learning-center-uploads", "group");
            Files.createDirectories(folder);
            file.transferTo(folder.resolve(fileName));
            group.setImage(fileName);
        }

        if (group.getStudentCount() == null) {
            group.setStudentCount(0);
        }

        groupService.addGroup(group);
        return "redirect:/groups";
    }




    @GetMapping("/image/{name:.+}")
    public ResponseEntity<Resource> image(@PathVariable("name") String name) {
        Path folder = Path.of(System.getProperty("user.home"), "learning-center-uploads", "group")
                .toAbsolutePath().normalize();
        Path file = folder.resolve(name).normalize();

        if (!Files.exists(file)) {
            return ResponseEntity.notFound().build();
        }

        MediaType type = MediaTypeFactory.getMediaType(name).orElse(MediaType.APPLICATION_OCTET_STREAM);

        return ResponseEntity.ok()
                .contentType(type)
                .body(new FileSystemResource(file));
    }




}
