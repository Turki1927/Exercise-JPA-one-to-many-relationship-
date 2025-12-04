package org.example.schoolmanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class Address {
    @Id
    private Integer Id;


    //area , street , buildingNumber ( Add all required validation )


    @NotEmpty(message = "area cannot be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String area;

    @NotEmpty(message = "street cannot be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String street;

    @NotNull(message = "buildingNumber cannot be null")
    @Positive(message = "buildingNumber must be a positive number")
    @Column(columnDefinition = "int not null")
    private  Integer buildingNumber;

    @OneToOne
    @JsonIgnore
    @MapsId
private  Teacher teacher;

}
