package com.springjdbc.Basic;

import com.springjdbc.DAO.StudentDao;
import com.springjdbc.DAO.StudentDaoImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("Running.....");
//        ApplicationContext context = new ClassPathXmlApplicationContext("jdbcConnections.xml");
        ApplicationContext context = new AnnotationConfigApplicationContext(jdbcConfig.class);
        StudentDao obj = context.getBean("getDao",StudentDao.class);
//        Student std = new Student(1192,"khushboo","Jind");

//        int res = obj.delete(1192);
//        Student std = obj.getStudent(1190);
//        System.out.println(std);
        List<Student> list = obj.getAllStudents();
        for(Student std : list){
            System.out.println(std);
        }



    }
}
