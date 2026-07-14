package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NotesService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Notes> items = new ArrayList<>();
    private long seq = 0;

    public List<Notes> findAll() {
        return items;
    }

    public Notes create(String name) {
        Notes item = new Notes(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Notes item) {
        System.out.println("created notes " + item.getId());
    }
}
