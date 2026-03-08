package com.coders.Mapping.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String deptName;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Employee> employees;

    
    public class MM {
    	@ManyToOne
    	@JoinColumn(name = "employee_id")
    	private Employee employee;
    }
   
    public class MO {

    	@ManyToOne
    	@JoinColumn(name = "employee_id")
    	private Employee employee;
    }

}