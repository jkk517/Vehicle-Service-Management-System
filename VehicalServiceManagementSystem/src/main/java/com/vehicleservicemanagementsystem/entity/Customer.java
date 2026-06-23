package com.vehicleservicemanagementsystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name= "customers")
@Getter         
@Setter          
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Data           
public class Customer {
     
	  @Id
	  @GeneratedValue(strategy =GenerationType.IDENTITY)
	  private Long customerId;
	  
	  @Column(nullable = false)
	  private String customerName;
	  
	  @Column(unique =true)
	  private String email;
	  
	  private String phoneNumber;
	  
	  private String address;
	  
	  
	  
	  
	  
	  
}
