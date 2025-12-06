package com.example.deontap01.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "hoc_sinh", schema = "dbo")
public class HocSinh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 100)
    @Nationalized
    @Column(name = "ten_hoc_sinh", length = 100)
    private String tenHocSinh;

    @Column(name = "tuoi")
    private Integer tuoi;

    @Column(name = "dang_hoc")
    private Boolean dangHoc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "truong_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private TruongHoc truong;

}