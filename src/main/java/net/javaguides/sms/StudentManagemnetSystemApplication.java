package net.javaguides.sms;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import net.javaguides.sms.entity.Address;
import net.javaguides.sms.entity.Student;
import net.javaguides.sms.entity.Teacher;
import net.javaguides.sms.repository.StudentRepository;
import net.javaguides.sms.repository.TeacherRepository;

@SpringBootApplication
public class StudentManagemnetSystemApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(StudentManagemnetSystemApplication.class, args);
    }

    private static final Logger logger = LoggerFactory.getLogger(StudentManagemnetSystemApplication.class);

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public void run(String... args) throws Exception {

        /* ================================
           ONE-TO-ONE MAPPING (SAFE INSERT)
        =================================*/

        // Check if teacher email already exists
        String email = "Anjali3S@gmail.com";
        Teacher existingTeacher = teacherRepository.findByEmail(email).orElse(null);


        if (existingTeacher == null) {

            Student s1 = new Student();
            s1.setFirstName("Anjali22");
            s1.setLastName("Shelke2");

            Student savedStudent = studentRepository.save(s1);
            logger.info("Saved student : {}", savedStudent.getFirstName());

            Teacher teacher = new Teacher();
            teacher.setFirstName("Shelke");
            teacher.setLastName("Anjali");
            teacher.setEmail(email);
            teacher.setSubject("Hindi");

            // set relation both sides
            teacher.setStudent(savedStudent);
            savedStudent.setTeacher(teacher);

            Teacher savedTeacher = teacherRepository.save(teacher);
            logger.info("Saved teacher : {}", savedTeacher.getFirstName());
        } else {
            logger.warn("Teacher with email {} already exists. Skipping insert.", email);
        }


        /* ================================
           ONE-TO-MANY MAPPING (SAFE INSERT)
        =================================*/

        // Avoid adding duplicate students each restart
        Student checkStudent = studentRepository.findByFirstName("Anjaliaddress");

        if (checkStudent == null) {

            Student st = new Student();
            st.setFirstName("Anjaliaddress");
            st.setLastName("Shelkeaddress");

            Address a1 = new Address();
            a1.setAddressId(131);
            a1.setStreet("pune");
            a1.setCity("chinchwad");
            a1.setCountry("india");
            a1.setStudent(st);

            Address a2 = new Address();
            a2.setAddressId(132);
            a2.setStreet("pune1");
            a2.setCity("chinchwad1");
            a2.setCountry("india1");
            a2.setStudent(st);

            List<Address> list = new ArrayList<>();
            list.add(a1);
            list.add(a2);

            st.setAddressList(list);

            Student savedSt = studentRepository.save(st);
            logger.info("Student created with addresses.");

        } else {
            logger.warn("Student with same name exists. Skipping one-to-many insert.");
        }
        
       
    }
}
