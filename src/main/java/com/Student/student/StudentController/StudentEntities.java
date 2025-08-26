package com.Student.student.StudentController;

import com.Student.student.StudentEntity.Entities;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/starts")
public class StudentEntities {

    private Map<Long,Entities> myEntities = new HashMap<>();//its a table and here store our entries

    @GetMapping
    public List<Entities>getAll(){
        return new ArrayList<>(myEntities.values());
    }

    @PostMapping
    public Boolean createEntry(@RequestBody Entities myEntry){
        myEntities.put(myEntry.getId(),myEntry);
        return true;

    }

    @DeleteMapping("/studentId/{id}")
    public Boolean deleteEntry(@PathVariable Long id ) {
        myEntities.remove(id);
        return Boolean.TRUE;
    }

    @PutMapping("/student/{id}")
    public Entities updateEntry(@PathVariable long id,@RequestBody Entities myEntry ){
     return myEntities.put(id,myEntry);
    }
}
