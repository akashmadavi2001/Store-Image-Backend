package com.website.product.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.website.product.Entity.ProDto;
import com.website.product.Entity.ProEntity;
import com.website.product.Service.ProServ;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RequestMapping("/product")
@CrossOrigin(origins = "http://localhost:3000/")
@RestController
public class ProControl {

    @Autowired
    private ProServ proServ;

    @GetMapping
    public List<ProEntity> showList() {
        return proServ.showList();
    }

    @GetMapping("/{id}")
    public ProEntity showData(@PathVariable Long id) {
        return proServ.showData(id);
    }

    @PostMapping
    public ProEntity savaData(@Valid @ModelAttribute ProDto proDto) {
        return proServ.saveData(proDto);
    }

    @PutMapping("/{id}")
    public ProEntity updateData(@PathVariable Long id, @Valid @ModelAttribute ProDto proDto) {
        return proServ.updateData(proDto, id);
    }

    @DeleteMapping("/{id}")
    public void deleteData(@PathVariable Long id) {
        proServ.deleteData(id);
    }
}
