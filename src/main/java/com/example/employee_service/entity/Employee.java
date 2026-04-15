package com.example.employee_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "employees")
@Data
public class Employee {
  @Id
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private long id;
  private String name;
  private String surname;
  private String birthDate;
  private String gender;

}
