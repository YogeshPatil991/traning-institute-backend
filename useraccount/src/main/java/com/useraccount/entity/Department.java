package com.useraccount.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "departments")
public class Department extends  BaseEntity {

    @Column(name = "name",  nullable = false, unique = true)
    private String name;

    @Column(name = "code",  nullable = false, unique = true)
    private String code;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "department")
    private Set<Student> students;

    @OneToMany(mappedBy = "department")
    private Set<Teacher> teachers;

    @Override
    public String toString() {
        return "Department{" +
                "name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", description='" + description + '\'' +
                ", students=" + students +
                ", teachers=" + teachers +
                '}';
    }
}
