package com.example.demo.tableperclass;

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
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Entity
public abstract class Resource {
	
	@Id
	//Not worked with=TABLE_PER_CLASS =>@GeneratedValue(strategy = GenerationType.IDENTITY)
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@GeneratedValue(strategy = GenerationType.TABLE,generator="resource_gen")
	@TableGenerator(
	        name = "resource_gen",
	        table = "id_generator",
	        pkColumnName = "gen_name",
	        valueColumnName = "gen_val",
	        pkColumnValue = "resource_id",
	        initialValue = 1000,
	        allocationSize = 4
	    )
	private Integer resourceId;
	private String resourceName;
	private int resourceSize;
	
}
