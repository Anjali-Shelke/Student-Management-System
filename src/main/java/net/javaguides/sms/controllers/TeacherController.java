package net.javaguides.sms.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import net.javaguides.sms.entity.Teacher;
import net.javaguides.sms.service.TeacherService;

@Controller
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // SHOW ALL TEACHERS
    @GetMapping("/teachers")
    public String listTeachers(Model model) {
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "teachers";
    }

    // SHOW CREATE FORM
    @GetMapping("/teachers/new")
    public String createTeacherForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "create_teacher";
    }

    // SAVE TEACHER (CREATE)
    @PostMapping("/teachers")
    public String saveTeacher(@Valid @ModelAttribute("teacher") Teacher teacher,
                              BindingResult result) {

        if (result.hasErrors()) {
            return "create_teacher";
        }

        teacherService.saveTeacher(teacher);
        return "redirect:/teachers";
    }

    // SHOW EDIT FORM
    @GetMapping("/teachers/edit/{id}")
    public String editTeacherForm(@PathVariable Long id, Model model) {
        Teacher teacher = teacherService.getTeacherById(id);
        model.addAttribute("teacher", teacher);
        return "edit_teacher";
    }

    // UPDATE TEACHER
    @PostMapping("/teachers/{id}")
    public String updateTeacher(@PathVariable Long id,
                                @Valid @ModelAttribute("teacher") Teacher teacher,
                                BindingResult result) {

        if (result.hasErrors()) {
            return "edit_teacher";
        }

        Teacher existing = teacherService.getTeacherById(id);

        existing.setFirstName(teacher.getFirstName());
        existing.setLastName(teacher.getLastName());
        existing.setEmail(teacher.getEmail());
        existing.setSubject(teacher.getSubject());

        teacherService.updateTeacher(existing);

        return "redirect:/teachers";
    }

    // DELETE TEACHER
    @GetMapping("/teachers/delete/{id}")
    public String deleteTeacher(@PathVariable("id") Long id) {
        teacherService.deleteTeacherById(id);
        return "redirect:/teachers";
    }

}
