package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.TableGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
@Entity(name = "JOINED_TABLE")
public abstract class BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "resource_gen")
	@TableGenerator(name = "resource_gen", table = "id_generator", pkColumnName = "gen_name", valueColumnName = "gen_val", pkColumnValue = "resource_id", initialValue = 1000, allocationSize = 4)
	private Long userId;
	private String userName;
	private String userAdharCard;
	private String userEmail;

}
