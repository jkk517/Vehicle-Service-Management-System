package com.app.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
    
  //  @Column(nullable = false, unique = true)
   // private String Email;

    private String specialization;

    private String phoneNumber;
    
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "user_id")
    private Users user;

}
