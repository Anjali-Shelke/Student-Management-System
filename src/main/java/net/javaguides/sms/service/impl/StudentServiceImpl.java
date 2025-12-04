
package net.javaguides.sms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.sms.entity.Student;
import net.javaguides.sms.exception.DuplicateEmailException;
import net.javaguides.sms.exception.InvalidIdException;
import net.javaguides.sms.exception.StudentNotFoundException;
import net.javaguides.sms.repository.StudentRepository;
import net.javaguides.sms.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student saveStudent(Student student) {

        // Check for duplicate email
        Optional<Student> existing = studentRepository.findByEmail(student.getEmail());
        if (existing.isPresent()) {
            throw new DuplicateEmailException("Email already exists: " + student.getEmail());
        }

        // Validate name
        if (student.getFirstName() == null || student.getFirstName().isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        return studentRepository.save(student);
    }

	 @Override
	    public Student getStudentById(Long id) {

	        if (id <= 0) {
	            throw new InvalidIdException("ID must be positive: " + id);
	        }

	        return  studentRepository.findById(id)
	                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
	    }

	@Override
	public Student updateStudent(Student student) {
	    Long id = student.getId();

	    studentRepository.findById(id)
	            .orElseThrow(() ->
	                new StudentNotFoundException("Cannot update. Student not found with id: " + id)
	            );

	    return studentRepository.save(student);
	}


	@Override
	public void deleteStudentById(Long id) {

	    studentRepository.findById(id)
	            .orElseThrow(() ->
	                new StudentNotFoundException("Cannot delete. Student not found with id: " + id)
	            );

	    studentRepository.deleteById(id);
	}

}


 

	


