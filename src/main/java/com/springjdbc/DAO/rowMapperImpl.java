package com.springjdbc.DAO;

import com.springjdbc.Basic.Student;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;

import java.sql.ResultSet;
import java.sql.SQLException;

public class rowMapperImpl implements RowMapper<Student> {
    @Nullable
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student st = new Student();
        st.setId(rs.getInt(1));
        st.setName(rs.getString(2));
        st.setCity(rs.getString(3));
        return st;
    }
}
