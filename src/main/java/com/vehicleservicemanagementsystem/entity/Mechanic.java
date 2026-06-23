package com.vehicleservicemanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Entity
@Table(name = "mechanics")
@Getter          
@Setter          
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Data           
public class Mechanic {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mechanicId;

    private String mechanicName;

    private String specialization;

    private String phoneNumber;

}
