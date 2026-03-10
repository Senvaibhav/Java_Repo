package org.example.springdemo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class Passport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer passport_id;

    private String passportNumber;
    private String issuingCountry;

    @OneToOne(mappedBy = "passport")
    @JsonIgnore
    private Employee employee;

}
