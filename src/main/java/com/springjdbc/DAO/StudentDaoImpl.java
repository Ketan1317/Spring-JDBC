package com.springjdbc.DAO;

import com.springjdbc.Basic.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class StudentDaoImpl implements StudentDao{
    private JdbcTemplate template;// Will be injected by bean

    public JdbcTemplate getTemplate() {
        return template;
    }

    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public int insert(Student student){
        String query = "insert into student values(?,?,?);";
        int res = this.template.update(query, String.valueOf(student.getId()),student.getName(),student.getCity());
        return res;
    }

    @Override
    public int update(Student std){
        String query = "update student set name=?,city =? where id=?";
        int res = template.update(query,std.getName(),std.getCity(),std.getId());
        return res;
    }

    @Override
    public int delete(int studentId) {
        String query = "delete from student where id=?";
        int res = template.update(query,studentId);
        return res;
    }

    @Override
    public Student getStudent(int id){
        String query = "select * from student where id=?";
//        RowMapper<Student> rowMapper = new rowMapperImpl();
        Student std = this.template.queryForObject(query,new rowMapperImpl(),id); // id is the parameter
        return std;
    }

    @Override
    public List<Student> getAllStudents() {
        String query = "select * from student;";
        List<Student> list = this.template.query(query,new rowMapperImpl());
        return list;
    }
}
