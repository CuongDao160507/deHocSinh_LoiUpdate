package com.example.deontap01.dto;

import com.example.deontap01.entity.HocSinh;
import com.example.deontap01.entity.TruongHoc;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HocSinhResponse {
    private Integer id;

    private String tenHocSinh;

    private Integer tuoi;

    private Boolean dangHoc;

    private String truong;

    public HocSinhResponse(HocSinh hocSinh) {
        this.id = hocSinh.getId();
        this.tenHocSinh = hocSinh.getTenHocSinh();
        this.tuoi = hocSinh.getTuoi();
        this.dangHoc = hocSinh.getDangHoc();
        this.truong = hocSinh.getTruong().getTenTruong();
    }
}
