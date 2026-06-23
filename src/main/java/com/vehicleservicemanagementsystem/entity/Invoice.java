package com.vehicleservicemanagementsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "invoices")
@Getter          
@Setter          
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Data            
public class Invoice {
		
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long invoiceId;

    private double amount;

    private LocalDate invoiceDate;

    private String paymentStatus;

    @OneToOne
    @JoinColumn(name = "service_id")
    private ServiceRecord serviceRecord;
	
}
