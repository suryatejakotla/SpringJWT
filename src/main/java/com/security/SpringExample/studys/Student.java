package com.security.SpringExample.studys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor

public class Student {
    private int id;
    private String name;
    private int age;
}
