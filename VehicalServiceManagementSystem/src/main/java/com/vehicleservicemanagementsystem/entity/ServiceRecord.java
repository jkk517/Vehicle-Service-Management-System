package com.vehicleservicemanagementsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity

@Table(name = "service_records")
@Getter          
@Setter          
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Data          
public class ServiceRecord {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		 private Long serviceId;

	    private LocalDate serviceDate;

	    private String serviceType;

	    private double cost;

	    private String remarks;
	    

	    @ManyToOne
	    @JoinColumn(name = "vehicle_id")
	    private Vehicle vehicle;
}
