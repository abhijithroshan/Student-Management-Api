package com.project.crud.ems_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

// the dto classs helps to transfer the data from client to server
public class EmployeeDto {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
}
