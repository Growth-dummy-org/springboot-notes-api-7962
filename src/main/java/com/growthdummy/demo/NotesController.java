package com.growthdummy.demo;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notess")
public class NotesController {

    private final NotesService service;

    public NotesController(NotesService service) {
        this.service = service;
    }

    @GetMapping
    public List<Notes> list() {
        return service.findAll();
    }

    @PostMapping
    public Notes create(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        // potential NullPointerException if "name" is absent (smell)
        return service.create(name.trim());
    }
}
