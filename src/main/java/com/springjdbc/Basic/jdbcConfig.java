package com.springjdbc.Basic;

import com.springjdbc.DAO.StudentDao;
import com.springjdbc.DAO.StudentDaoImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class jdbcConfig {
    @Bean("ds")
    public DriverManagerDataSource getDataSource(){
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/springjdbc");
        ds.setUsername("root");
        ds.setPassword("Ketan@1317");
        return ds;
    }

    @Bean("template")
    public JdbcTemplate getTemplate(){
        JdbcTemplate template = new JdbcTemplate();
        template.setDataSource(getDataSource());
        return template;
    }
    @Bean("getDao")
    public StudentDao getDAO(){
        StudentDaoImpl std = new StudentDaoImpl();
        std.setTemplate(getTemplate());
        return std;
    }
}
