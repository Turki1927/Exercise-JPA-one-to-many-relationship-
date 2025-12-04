package org.example.schoolmanagementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Teacher {

//id , name , age , email , salary ( Add all required validation )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer Id;


    @NotEmpty(message = "please enter your name")
    @Column(columnDefinition = "VARCHAR(20) NOT NULL")
    private String name;

    @NotNull(message = "please enter your age")
    @Column(columnDefinition = "INT NOT NULL")
    private Integer age ;

    @NotEmpty(message = "please enter email")
    @Column(columnDefinition = "VARCHAR(30) NOT NULL UNIQUE")
    @Email
    private String email;


    @NotNull(message = "please enter your salary")
    @Column(columnDefinition = "DOUBLE NOT NULL ")
    private Double salary;



    @OneToOne(cascade = CascadeType.ALL, mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private  Address address;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "teacher")
    private Set<Course> courses;
}
