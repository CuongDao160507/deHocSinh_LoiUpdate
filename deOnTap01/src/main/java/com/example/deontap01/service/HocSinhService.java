package com.example.deontap01.service;

import com.example.deontap01.dto.HocSinhRequest;
import com.example.deontap01.dto.HocSinhResponse;
import com.example.deontap01.entity.HocSinh;
import com.example.deontap01.repository.HocSinhRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HocSinhService {
    @Autowired
    private HocSinhRepository hocSinhRepository;

    public List<HocSinhResponse> getAllHocSinh() {
        return hocSinhRepository.findAll().stream().map(HocSinhResponse::new).toList();
    }

    public HocSinhResponse getHocSinhById(Integer id){
        HocSinh hocSinh = hocSinhRepository.findById(id).get();
        return new HocSinhResponse(hocSinh);
    }

    public void addHocSinh(HocSinhRequest hocSinhRequest) {
        HocSinh hocSinh = new HocSinh();
        BeanUtils.copyProperties(hocSinhRequest, hocSinh);
        hocSinhRepository.save(hocSinh);
    }

    public void updateHocSinh(HocSinhRequest hocSinhRequest) {
        HocSinh hocSinh = new HocSinh();
        BeanUtils.copyProperties(hocSinhRequest, hocSinh);
        hocSinhRepository.save(hocSinh);
    }

    public void deleteHocSinh(Integer id) {
        hocSinhRepository.deleteById(id);
    }

    public Page<HocSinh> getAll(Integer page) {
        Pageable pageable = PageRequest.of(page, 5);
        return hocSinhRepository.findAll(pageable);
    }

}
