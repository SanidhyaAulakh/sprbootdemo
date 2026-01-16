package com.wip.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.wip.entity.SEmployee;
import com.wip.repository.SEmployeeRepository;

@RestController
@RequestMapping("/emp")
public class SEmployeeController {

    private final SEmployeeRepository repo;

    public SEmployeeController(SEmployeeRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public SEmployee save(@RequestBody SEmployee emp) {
        return repo.save(emp);
    }

    @GetMapping
    public List<SEmployee> all() {
        return repo.findAll();
    }
}