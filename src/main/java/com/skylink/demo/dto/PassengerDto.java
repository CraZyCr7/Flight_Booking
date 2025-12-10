package com.skylink.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PassengerDto {

    @NotBlank
    private String fullName;

    private Integer age;

    private String gender;

    private String idProofType;

    private String idProofNumber;
}
