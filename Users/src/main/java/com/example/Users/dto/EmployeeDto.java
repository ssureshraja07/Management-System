package com.example.Users.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class EmployeeDto {

    private long id;
    private String firstName;
    private String lastName;
    private String email;

}
