package com.example.dataqualitychecker.Controller;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/data")
public class DataController {
    private final JdbcTemplate jdbcTemplate;
    private static final int PAGE_SIZE = 20;

    public DataController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/{table}")
    public List<Map<String, Object>> getTableData(
            @PathVariable String table,
            @RequestParam(defaultValue = "0") int page) {

        // Calculate offset
        int offset = page * PAGE_SIZE;

        // Build query with LIMIT and OFFSET
        String sql = "SELECT * FROM " + table + " LIMIT ? OFFSET ?";

        return jdbcTemplate.queryForList(sql, PAGE_SIZE, offset);
    }
}