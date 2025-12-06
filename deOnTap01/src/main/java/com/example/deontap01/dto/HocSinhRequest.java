package com.example.deontap01.dto;

import com.example.deontap01.entity.TruongHoc;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
public class HocSinhRequest {
    private Integer id;

    @NotBlank(message = "Ten hoc sinh khong duoc de trong.")
    private String tenHocSinh;

    @NotNull(message = "Tuoi khong duoc de trong.")
    private Integer tuoi;

    private Boolean dangHoc;

    private TruongHoc truong;
}
