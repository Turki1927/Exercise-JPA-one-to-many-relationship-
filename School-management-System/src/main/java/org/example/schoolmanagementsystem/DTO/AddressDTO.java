package org.example.schoolmanagementsystem.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    private Integer teacher_id;

    @NotEmpty(message = "area cannot be empty")
    private String area;

    @NotEmpty(message = "street cannot be empty")
    private String street;

    @NotNull(message = "buildingNumber cannot be null")
    @Positive(message = "buildingNumber must be a positive number")
    private  Integer buildingNumber;
}
