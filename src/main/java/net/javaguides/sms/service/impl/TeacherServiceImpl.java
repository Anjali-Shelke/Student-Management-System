package net.javaguides.sms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.sms.entity.Teacher;
import net.javaguides.sms.exception.DuplicateEmailException;
import net.javaguides.sms.exception.TeacherNotFoundException;
import net.javaguides.sms.repository.TeacherRepository;
import net.javaguides.sms.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    @Autowired
    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher saveTeacher(Teacher teacher) {

        // Check duplicate email
        Optional<Teacher> existing = teacherRepository.findByEmail(teacher.getEmail());
        if (existing.isPresent()) {
            throw new DuplicateEmailException("Teacher email already exists: " + teacher.getEmail());
        }

        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new TeacherNotFoundException("Teacher not found: " + id));
    }


    @Override
    public Teacher updateTeacher(Teacher teacher) {
        // (Optional) you can also check duplicate here
        return teacherRepository.save(teacher);
    }

    @Override
    public void deleteTeacherById(Long id) {
        teacherRepository.deleteById(id);
    }
}
