package com.example.deontap01.controller;

import com.example.deontap01.dto.HocSinhRequest;
import com.example.deontap01.dto.HocSinhResponse;
import com.example.deontap01.entity.HocSinh;
import com.example.deontap01.entity.TruongHoc;
import com.example.deontap01.repository.AccountRepository;
import com.example.deontap01.repository.TruongHocRepository;
import com.example.deontap01.service.HocSinhService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hoc-sinh")
@CrossOrigin(origins = "http://localhost:5173")
public class HocSinhController {
    @Autowired
    private HocSinhService hocSinhService;

    @Autowired
    private TruongHocRepository truongHocRepository;

    @GetMapping("/truong-hoc")
    public List<TruongHoc> getAllTruongHoc(){
        return truongHocRepository.findAll();
    }

    @GetMapping("/display")
    public List<HocSinhResponse> display() {
        return hocSinhService.getAllHocSinh();
    }

    @GetMapping("/{id}")
    public HocSinhResponse detail(@PathVariable("id") Integer id ) {
        return hocSinhService.getHocSinhById(id);
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0", name = "page") Integer page) {
        return ResponseEntity.ok(hocSinhService.getAll(page));
    }

    @PostMapping("/add")
    public void add(@RequestBody @Valid HocSinhRequest hocSinhRequest) {
        hocSinhService.addHocSinh(hocSinhRequest);
    }

    @PutMapping("/update")
    public void update(@RequestBody @Valid HocSinhRequest hocSinhRequest) {
        hocSinhService.updateHocSinh(hocSinhRequest);
    }

    @DeleteMapping("/delete")
//     ?id=${id}
//    /${id}
    public void delete(@RequestParam("id") Integer id) {
        hocSinhService.deleteHocSinh(id);
    }
}
