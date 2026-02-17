package com.example.database.repo;

import com.example.database.model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepo {


    private final JdbcTemplate jdbcTemplate;
//    private Jdbc  jdbcTemplate;
    public StudentRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Student> getAll() {
        String sql = "select * from student";
        System.out.println("we reached in getAll function !");
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Student.class));
    }

    public Student getById(int ide) {
        String sql = "SELECT * FROM student WHERE id = ?";
        System.out.println("we reached till this query line keep checking budy you will find it !");
        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(Student.class),
                ide
        );
    }
}
