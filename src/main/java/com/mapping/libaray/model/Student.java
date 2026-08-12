package com.mapping.libaray.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "student")
@Schema(name="Student Model", description = "This Is The Student Model")
@SecurityScheme(
		name = "Bearer Authentication",
		type = SecuritySchemeType.HTTP,
		bearerFormat = "Jwt",
		scheme = "bearer"
		)
@Setter
@Getter
@ToString
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Student  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	@Hidden
	private int id;
	
	
	@Column(name = "student_standerd_id")
	private String studentId;

	@Column(name = "student_name")
	private String name;

	@Column(name = "student_email")
	private String email;
	
	
	@Column(name = "student_password")
	private String password;

	@Column(name = "student_roll_no")
	private double rollNo;

	@Column(name = "student_contact")
	private long contact;

	@Column(name = "student_id_card_no")
	private String idCardNo;

	@Column(name = "student_geneder")
	private String gender;

	@Column(name = "active")
	private boolean active;
	
	@Column(name = "student_age")
	@Version
	private int age;
	
	
//	 this is the auditing concept in spring boot application
	@Temporal(TemporalType.TIMESTAMP)
	@CreatedDate
	@Column(name = "student_create_date", updatable = false)
	private Date createDate;
	
	@Temporal(TemporalType.TIMESTAMP)
	@LastModifiedDate
	@Column(name = "student_last_modifying_date")
	private Date lastModifiedDate;
	
	
	@CreatedBy
	@Column(name = "student_create_date_by")
	private String createBy;
	
	
	@LastModifiedBy
	@Column(name = "student_last_update_date")
	private String lastUpdateBy;

//	 this is the mapping concept
	
	@OneToOne(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private Department department;

	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private List<Books> books;

	@OneToOne(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private Branch branch;

	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private List<Address> address;
	
	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name="stduent_role",
	           joinColumns = 
	        		   @JoinColumn(name="student_id", referencedColumnName = "student_id"),
	           inverseJoinColumns =
	                   @JoinColumn(name="role_id", referencedColumnName = "role_id")
	          
			)
	private Set<Roles> roles;
	
	public Student(String name, String email, double rollNo, long contact, String idCardNo, String gender,
			boolean active, int age, Department department, List<Books> books, Branch branch, List<Address> address) {
		super();
		this.name = name;
		this.email = email;
		this.rollNo = rollNo;
		this.contact = contact;
		this.idCardNo = idCardNo;
		this.gender = gender;
		this.active = active;
		this.age = age;
		this.department = department;
		this.books = books;
		this.branch = branch;
		this.address = address;
	} 
	
//	this is the entity life cycle management
	
//	this method is belongs to after saving the data we are calling
	@PrePersist
	public void afterSavingStudent() {
		System.out.println("Before Loading Student : "+this.name);
	}
	
//	this method is belongs to the before saving the data we are calling
	@PostPersist
	public void beforeSaveingStudent() {
		System.out.println("After Loading Student : "+this.name);
	}
	
	
//	after updating started at the time is coming 
	@PreUpdate
	public void afterUpdatingStudent() {
		System.out.println("Before Updating Student : "+this.name);
	}
	
//	updating completed at the time is coming when  your response is success
	@PostUpdate
	public void beforeUpdatingStudent() {
		System.out.println("After Updating Student : "+this.name);
	}
	
//	after remove data this method is working
	@PreRemove
	public void afterDeletingStudent() {
		System.out.println("Before deleting student : "+this.name);
	}
	
// deleted data is successfully done at the time this method is come
	@PostRemove
	public void beforeRemoveStudent() {
		System.out.println("After Remove Student : "+this.name);
	}
	
	
//	 when you get the data at the time is coming this method 
	@PostLoad
	public void afterLoadingStudent() {
		System.out.println("After Loading Student : "+this.name);
	}

	

}
